<template>
  <div class="content">

    <div class="content_title_text">订单信息</div>
    <div class="content_find_add">
      <div class="content_find_box">
        <el-select
            v-model="search.typeId"
            filterable
            placeholder="请选择房间类型"
            size="small"
            style="width: 200px; margin-right: 10px"
        >
          <el-option
              v-for="item in typeOptions"
              :key="item.value"
              :label="item.label"
              :value="item.value">
          </el-option>
        </el-select>
        <el-button class="icon_search" type="success" size="small" @click="load">查询</el-button>
      </div>

    </div>


    <!--信息显示-->
    <!--data绑定'tableData'-->
    <el-table class="content_table" :data="tableData" border :fit="true" stripe
              :cell-style="{ textAlign:'center'}" :header-cell-style="{ textAlign:'center'}">
      <!--展示prop="tableData中的属性值"-->

      <el-table-column prop="orderUser" label="预定用户"></el-table-column>
      <el-table-column prop="orderType" label="预定房型"></el-table-column>
      <el-table-column prop="orderRoom" label="房间号"></el-table-column>
      <el-table-column prop="dayStart" label="入住时间"></el-table-column>
      <el-table-column prop="dayEnd" label="退房时间"></el-table-column>
      <el-table-column prop="settlement" label="总计金额/元"></el-table-column>
      <el-table-column prop="time" label="创建时间"></el-table-column>
      <el-table-column prop="textarea" label="备注"></el-table-column>

      <el-table-column fixed="right" label="操作">
        <template slot-scope="scope">
<!--          <el-button type="text" size="small" @click="edit(scope.row)">编辑</el-button>-->

          <el-popconfirm title="确定删除吗？" @confirm="del(scope.row.orderId)" style="margin-left: 10px">
            <el-button size="small" type="text" slot="reference">删除</el-button>
          </el-popconfirm>
        </template>
      </el-table-column>

    </el-table>

    <!--分页-->
    <div class="block">
      <el-pagination

          background
          @current-change="handleCurrentChange"
          :current-page="pageNum"
          :page-size="8"
          layout="total, prev, pager, next"
          :total="total">
      </el-pagination>
    </div>



  </div>
</template>


<script>
/*引入request*/
import request from "@/utils/request";


export default {
  data() {
    return {
      input: '',
      pageNum: 1,
      total: 0,
      search: {
        typeId:''
      },
      tableData: [],
      userData:{},
      typeData:{},
      roomData:{},
      typeOptions: [
        { value: '0', label: '全部房型' },
        { value: '1', label: '优选大床房（无窗）' },
        { value: '2', label: '智选大床房（有窗）' },
        { value: '3', label: '智享大床房（有窗）' },
        { value: '4', label: '智享双床房（有窗）' },
        { value: '5', label: '智享亲子房（有窗）' },
        { value: '6', label: '智享三人房（有窗）' }
      ],
    }
  },
  //实例创建完成后调用
  created() {
    this.search.typeId='0';
    this.load();
    this.loadUser();
    this.loadRoomType();
    this.loadRoomNumber();
  },
  //方法
  methods: {

    // 页码变化时的回调
    handleCurrentChange(pageNum) {
      this.pageNum = pageNum;
      this.load();
    },


    // 点击编辑，打开模态框，回显当前对象的信息
    edit(row) {
      this.form = JSON.parse(JSON.stringify(row));
      this.$nextTick(() => {
        if(this.$refs.tx && this.$refs.tx.clearFiles) {
          this.$refs.tx.clearFiles()
        }
      });
      this.dialogVisible = true;
    },
    //新增保存按钮事件调用，id为空
    //判断id是否为空，为空则走新增接口，如果有id则走编辑接口
    save() {
      if (!this.form.orderId) { //id为空，走新增接口
        request.post("/orders", this.form).then(res => { //post请求把form对象传到后端，后端写逻辑把form存到数据库里
          if (res.code === '0') { //如果接口调用成功，则把模态框关闭，重新加载一下数据库的数据
            this.$notify.success("新增成功");
            this.dialogVisible = false;
            this.load();
          } else {
            this.$notify.error(res.msg); // 如果不成功，返回报错信息
          }
        })
      } else {
        request.post("/orders/edit", this.form).then(res => { //post请求把form对象传到后端，后端写逻辑把form存到数据库里
          if (res.code === '0') { //如果接口调用成功，则把模态框关闭，重新加载一下数据库的数据
            this.$notify.success("修改成功");
            this.dialogVisible = false;
            this.load();
          } else {
            this.$notify.error(res.msg); // 如果不成功，返回报错信息
          }
        })
      }
    },

    // 根据ID删除某条数据
    del(orderId) {
      request.delete("/orders/" + orderId).then(res => {
        if (res.code === '0') {
          this.$notify.success('删除成功');
          this.load();
          //获取订单对应的房间id
          const order = this.tableData.find(item => item.orderId === orderId);
          /*console.log("返回数据:", order.roomId);*/
          //修改房间状态为空闲
          return request.post(`/room/updateStatus/${order.roomId}/空闲`);
        } else {
          this.$notify.error(res.msg);
        }
      });
    },

    // 加载订单用户信息
    loadUser() {
      request.get("/user/alldata").then(res => {
        if (res.code === '0') {
          this.userData = res.data;
        } else {
          this.$notify.error(res.msg)
        }

      });
    },
    // 加载房型分类信息
    loadRoomType() {
      request.get("/roomtype/alldata").then(res => {
        if (res.code === '0') {
          this.typeData = res.data;
        } else {
          this.$notify.error(res.msg)
        }

      });
    },
    // 加载房间号信息
    loadRoomNumber() {
      request.get("/room/alldata").then(res => {
        if (res.code === '0') {
          this.roomData = res.data;
        } else {
          this.$notify.error(res.msg)
        }

      });
    },

    /*调用接口获取数据*/
    load() {
      /*console.log("search:",this.search);*/
      request.post("/orders/page?pageNum=" + this.pageNum, this.search).then(res => {
        if (res.code === '0') {
          this.tableData = res.data.list;
          this.total = res.data.total;
        } else {
          this.$notify.error(res.msg);
        }
      });
    },
  },
}
</script>

