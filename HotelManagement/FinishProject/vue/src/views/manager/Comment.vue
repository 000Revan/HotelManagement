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

      <el-table-column prop="id" label="评论ID"></el-table-column>
      <el-table-column prop="typeName" label="房型名称"></el-table-column>
      <el-table-column prop="userName" label="评论人"></el-table-column>
      <el-table-column prop="content" label="评论内容"></el-table-column>
      <el-table-column prop="time" label="评论时间"></el-table-column>

      <el-table-column fixed="right" label="操作">
        <template slot-scope="scope">

          <el-popconfirm title="确定删除吗？" @confirm="del(scope.row.id)" style="margin-left: 10px">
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
    this.loadRoomType();
  },
  //方法
  methods: {

    // 页码变化时的回调
    handleCurrentChange(pageNum) {
      this.pageNum = pageNum;
      this.load();
    },


    // 根据ID删除某条数据
    del(id) {
      request.delete("/comment/" + id).then(res => {
        if (res.code === '0') {
          this.$notify.success('删除成功');
          this.load();
        } else {
          this.$notify.error(res.msg);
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

    /*调用接口获取数据*/
    // 在load方法中，确保search.typeId正确传递
    load() {
      request.post("/comment/page?pageNum=" + this.pageNum, this.search).then(res => {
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

