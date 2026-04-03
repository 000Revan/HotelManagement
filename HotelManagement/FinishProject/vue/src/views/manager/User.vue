<template>
  <div class="content">

    <div class="content_title_text">普通用户管理</div>
    <div class="content_find_add">
      <div class="content_find_box">
        <el-input class="icon_search_text" placeholder="请输入用户名查询" size="small" v-model="search.userName">
          <i slot="suffix" class="el-input__icon el-icon-search"></i>
        </el-input>
        <el-button class="icon_search" type="success" size="small" @click="load">查询</el-button>
      </div>
      <div class="content_add_box">
        <!--批量导出exel-->
        <el-button class="button_add" size="small" type="warning" @click="exp" style="border-radius: 1px;width: 100px;text-align: center">导出excel</el-button>
        <!--批量导入exel-->
        <el-upload class="button_add" :action="'http://localhost:9090/user/upload?token=' + token" style="display: inline-block"
                   :on-success="impSuccessUpload" :show-file-list="false">
          <el-button size="small" type="primary">导入excel</el-button>
        </el-upload>

        <el-button class="button_add" type="success" size="small" @click="add">新增</el-button>
      </div>
    </div>


    <!--信息显示-->
    <!--data绑定'tableData'-->
    <el-table class="content_table" :data="tableData" border :fit="true" stripe
              :cell-style="{ textAlign:'center'}" :header-cell-style="{ textAlign:'center'}">
      <!--展示prop="tableData中的属性值"-->
      <el-table-column label="头像">
        <template v-slot="scope">
          <el-image :src="scope.row.avatar" :preview-src-list="[scope.row.avatar]"
                    style="width: 50px; height: 50px; border-radius: 50%"></el-image>
        </template>
      </el-table-column>
      <el-table-column prop="userName" label="用户名"></el-table-column>
      <el-table-column prop="age" label="年龄"></el-table-column>
      <el-table-column prop="gender" label="性别"></el-table-column>
      <el-table-column prop="phone" label="手机号"></el-table-column>
      <el-table-column prop="email" label="邮箱"></el-table-column>

      <el-table-column fixed="right" label="操作">
        <template slot-scope="scope">
<!--          <el-button @click="handleClick(scope.row)" type="text" size="small">查看</el-button>-->
          <el-button type="text" size="small" @click="edit(scope.row)">编辑</el-button>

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

    <!--模态框-->
    <!--新增按钮-->
    <el-dialog title="请填写信息" :visible.sync="dialogVisible" width="40%">
      <el-form :model="form" label-position="right" label-width="100px" style="padding-right: 40px">
        <el-form-item label="头像">
          <el-upload
              class="avatar-uploader"
              action="http://localhost:9090/files/upload"
              :show-file-list="false"
              :on-success="handleAvatarSuccess">
            <img v-if="form.avatar" :src="form.avatar" class="avatar">
            <i v-else class="el-icon-plus avatar-uploader-icon"></i>
          </el-upload>
        </el-form-item>
        <el-form-item label="用户名">
          <el-input size="small" v-model="form.userName" placeholder="请输入用户名"></el-input>
        </el-form-item>
        <el-form-item label="密码">
          <el-input size="small" v-model="form.password" placeholder="请输入密码"></el-input>
        </el-form-item>
        <el-form-item label="性别">
          <el-radio-group size="small" v-model="form.gender">
            <el-radio label="男"></el-radio>
            <el-radio label="女"></el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="年龄">
          <el-input size="small" v-model="form.age" placeholder="请输入手机号"></el-input>
        </el-form-item>
        <el-form-item label="电话">
          <el-input size="small" v-model="form.phone" placeholder="请输入手机号"></el-input>
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input size="small" v-model="form.email" placeholder="请输入邮箱"></el-input>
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
      token: localStorage.getItem("token"),
    }
  },
  //实例创建完成后调用
  created() {
    this.load();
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
      this.form = {};
      this.dialogVisible = true;
    },
    //excel导入成功之后，提示用户并重新加载数据
    impSuccessUpload() {
      this.$notify.success('导入成功');
      this.load();
    },
    // 批量导出点击事件：调用接口
    exp() {
      location.href = 'http://localhost:9090/user/export?token=' + this.token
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
      if (!this.form.id) { //id为空，走新增接口
        this.form.role = 2;
        request.post("/user", this.form).then(res => { //post请求把form对象传到后端，后端写逻辑把form存到数据库里
          if (res.code === '0') { //如果接口调用成功，则把模态框关闭，重新加载一下数据库的数据
            this.$notify.success("新增成功");
            this.dialogVisible = false;
            this.load();
          } else {
            this.$notify.error(res.msg); // 如果不成功，返回报错信息
          }
        })
      } else {
        request.post("/user/edit", this.form).then(res => { //post请求把form对象传到后端，后端写逻辑把form存到数据库里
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
    del(id) {
      request.delete("/user/" + id).then(res => {
        if (res.code === '0') {
          this.$notify.success('删除成功');
          this.load();
        } else {
          this.$notify.error(res.msg);
        }
      });
    },
    //头像
    handleAvatarSuccess(res) {
      this.form.avatar = res.data;
    },

    /*调用接口获取管理员数据*/
    load() {
      request.post("/user/page?pageNum=" + this.pageNum, this.search).then(res => {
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