<template>
    <div class="content">

        <div class="content_title_text">酒店房型管理</div>
        <div class="content_find_add">
            <div class="content_find_box" >

                <el-input class="icon_search_text" placeholder="请输入房型名称" size="small" v-model="search.typeName" >
                    <i slot="suffix" class="el-input__icon el-icon-search"></i>
                </el-input>
                <el-button class="icon_search" type="success" size="small"@click="load">查询</el-button>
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

              <el-table-column prop="typeName" label="房型名称"></el-table-column>
              <el-table-column prop="price" label="房型价格/晚"></el-table-column>
              <el-table-column prop="maxGuest" label="最大人数"></el-table-column>
              <el-table-column prop="bedType" label="床型配置"></el-table-column>
              <el-table-column prop="area" label="房间面积/㎡"></el-table-column>

              <el-table-column label="房间图片">
                <template v-slot="scope">
                  <el-image :src="scope.row.roomImage" :preview-src-list="[scope.row.roomImage]"
                            style="width: auto; height:80px;"></el-image>
                </template>
              </el-table-column>

              <el-table-column prop="description" label="描述信息"></el-table-column>

                <el-table-column fixed="right" label="操作">
                    <template slot-scope="scope">
                        <el-button type="text" size="small" @click="edit(scope.row)">编辑</el-button>

                        <el-popconfirm title="确定删除吗？" @confirm="del(scope.row.typeId)" style="margin-left: 10px">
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
                        :page-size="6"
                        layout="total, prev, pager, next"
                        :total="total">
                </el-pagination>
            </div>

        <!--模态框-->
      <el-dialog title="请填写信息" :visible.sync="dialogVisible" width="40%">
        <el-form :model="form" label-position="right" label-width="100px" style="padding-right: 40px">
          <el-form-item label="房型名称">
            <el-input size="small" v-model="form.typeName" placeholder="请输入房型名称"></el-input>
          </el-form-item>
          <el-form-item label="房型价格/晚">
            <el-input size="small" v-model="form.price" placeholder="请输入房型价格/晚"></el-input>
          </el-form-item>
          <el-form-item label="最大人数">
            <el-input size="small" v-model="form.maxGuest" placeholder="请输入最大人数"></el-input>
          </el-form-item>
          <el-form-item label="床型配置">
            <el-input size="small" v-model="form.bedType" placeholder="请输入床型配置"></el-input>
          </el-form-item>
          <el-form-item label="房间面积/㎡">
            <el-input size="small" v-model="form.area" placeholder="请输入房间面积/㎡"></el-input>
          </el-form-item>
          <el-form-item label="房间图片">
            <el-upload
                class="avatar-uploader"
                action="http://localhost:9090/files/upload"
                :show-file-list="false"
                :on-success="handleAvatarSuccess">
              <img v-if="form.roomImage" :src="form.roomImage" class="avatar">
              <i v-else class="el-icon-plus avatar-uploader-icon"></i>
            </el-upload>
          </el-form-item>
          <el-form-item label="房间描述">
            <el-input size="small" v-model="form.description" placeholder="请输入房间描述"></el-input>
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
                total:0,
                search:{},
                tableData: []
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
          //头像
          handleAvatarSuccess(res) {
            this.form.roomImage = res.data;
          },

            // 点击新增按钮点击事件调用,打开模态框并清空数据
            add() {
                this.form = {};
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
                if (!this.form.typeId) { //id为空，走新增接口
                    request.post("/roomtype", this.form).then(res => { //post请求把form对象传到后端，后端写逻辑把form存到数据库里
                        if (res.code === '0') { //如果接口调用成功，则把模态框关闭，重新加载一下数据库的数据
                            this.$notify.success("新增成功");
                            this.dialogVisible = false;
                            this.load();
                        } else {
                            this.$notify.error(res.msg); // 如果不成功，返回报错信息
                        }
                    })
                } else {
                    request.post("/roomtype/edit", this.form).then(res => { //post请求把form对象传到后端，后端写逻辑把form存到数据库里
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
            del(typeId) {
                request.delete("/roomtype/" + typeId).then(res => {
                    if (res.code === '0') {
                        this.$notify.success('删除成功');
                        this.load();
                    } else {
                        this.$notify.error(res.msg);
                    }
                });
            },

            /*调用接口获取数据*/
            load() {
                request.post("/roomtype/page?pageNum=" + this.pageNum, this.search).then(res => {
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