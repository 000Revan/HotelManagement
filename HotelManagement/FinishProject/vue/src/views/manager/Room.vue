<template>
  <div class="content">

    <div class="content_title_text">酒店客房管理</div>
    <div class="content_find_add">
      <div class="content_find_box">
        <el-input class="icon_search_text" placeholder="请输入房间号" size="small" v-model="search.roomNumber">
          <i slot="suffix" class="el-input__icon el-icon-search"></i>
        </el-input>
        <el-button class="icon_search" type="success" size="small" @click="load">查询</el-button>
      </div>
      <div class="content_add_box">
        <el-button class="button_add" type="success" size="small" @click="add">新增</el-button>
      </div>
    </div>


    <!--信息显示-->
    <!--data绑定'tableData'-->
    <el-table class="content_table" :data="tableData" border :fit="true" stripe
              :cell-style="{ textAlign:'center'}" :header-cell-style="{ textAlign:'center'}">
      <!--展示prop="tableData中的属性值"-->

      <el-table-column prop="roomNumber" label="房间号"></el-table-column>
      <el-table-column prop="floor" label="房间楼层"></el-table-column>
      <el-table-column prop="typeName" label="所属房型"></el-table-column>
      <el-table-column prop="status" label="房间状态"></el-table-column>
      <el-table-column prop="notice" label="备注"></el-table-column>

      <el-table-column fixed="right" label="操作">
        <template slot-scope="scope">
          <el-button type="text" size="small" @click="edit(scope.row)">编辑</el-button>

          <el-popconfirm title="确定删除吗？" @confirm="del(scope.row.roomId)" style="margin-left: 10px">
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


    <!--模态框-->
    <el-dialog title="请填写信息" :visible.sync="dialogVisible" width="40%">
      <el-form :model="form" label-position="right" label-width="100px" style="padding-right: 40px">
        <el-form-item label="房间号">
          <el-input size="small" v-model="form.roomNumber" placeholder="请输入房间号"></el-input>
        </el-form-item>
        <el-form-item label="房间楼层">
          <el-input size="small" v-model="form.floor" placeholder="请输入房间楼层"></el-input>
        </el-form-item>

        <el-form-item label="所属房型">
          <el-select size="small" style="width: 100%" v-model="form.typeId">
            <el-option v-for="item in typeData" :value="item.typeId" :label="item.typeName" :key="item.typeId"></el-option>
          </el-select>
        </el-form-item>


        <el-form-item label="房间状态">
          <el-select size="small" style="width: 100%" v-model="form.status" placeholder="请选择房间状态">
            <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value"></el-option>
          </el-select>
        </el-form-item>

        <el-form-item label="房间备注">
          <el-input size="small" v-model="form.notice" placeholder="请输入备注"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button size="small" @click="dialogVisible = false">取 消</el-button>
        <el-button size="small" type="primary" @click="save">保 存</el-button>
      </div>
    </el-dialog>

  </div>
</template>


<script>
/*引入request*/
import request from "@/utils/request";


export default {
  data() {
    return {
      form: {},/*承接用户新增输入的数据*/
      dialogVisible: false,/*新增模态框*/
      input: '',
      pageNum: 1,
      total: 0,
      search: {},
      tableData: [],
      roomStatus: {},
      typeData:{},
      statusOptions: [  // 定义房间状态选项
        { value: '空闲', label: '空闲' },
        { value: '已入住', label: '已入住' },
        { value: '待清理', label: '待清理' },
        { value: '维修中', label: '维修中' }
      ],
    }
  },
  //实例创建完成后调用
  created() {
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

    // 点击新增按钮点击事件调用,打开模态框并清空数据
    add() {
      this.form = {
        status: '空闲' // 设置默认状态
      };
      this.dialogVisible = true;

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
      if (!this.form.roomId) { //id为空，走新增接口
        request.post("/room", this.form).then(res => { //post请求把form对象传到后端，后端写逻辑把form存到数据库里
          if (res.code === '0') { //如果接口调用成功，则把模态框关闭，重新加载一下数据库的数据
            this.$notify.success("新增成功");
            this.dialogVisible = false;
            this.load();
          } else {
            this.$notify.error(res.msg); // 如果不成功，返回报错信息
          }
        })
      } else {
        request.post("/room/edit", this.form).then(res => { //post请求把form对象传到后端，后端写逻辑把form存到数据库里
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
    del(roomId) {
      request.delete("/room/" + roomId).then(res => {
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
    load() {
      request.post("/room/page?pageNum=" + this.pageNum, this.search).then(res => {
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

