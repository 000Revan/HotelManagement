<template>
    <div class="content">

        <div class="content_title_text">公告管理</div>
        <div class="content_find_add">
            <div class="content_find_box" >
                <el-input class="icon_search_text" placeholder="请输入标题查询" size="small" v-model="search.title" >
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
                <el-table-column prop="title" label="标题"></el-table-column>
                <!--<el-table-column prop="content" label="公告内容"></el-table-column>-->
                <el-table-column label="公告内容">
                    <template v-slot="scope">
                        <el-button size="small" type="primary" @click="initEditorView(scope.row.content)">查看</el-button>
                    </template>
                </el-table-column>


                <el-table-column prop="time" label="发布时间"></el-table-column>

                <el-table-column fixed="right" label="操作">
                    <template slot-scope="scope">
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
                <el-form-item label="标题">
                    <el-input size="small" v-model="form.title" placeholder="请输入标题"></el-input>
                </el-form-item>

                <!--编辑器渲染容器-->
                <el-form-item prop="content" label="公告内容">
                    <div id="editor"></div>
                </el-form-item>

            </el-form>
            <div slot="footer" class="dialog-footer">
                <el-button size="small" @click="dialogVisible = false">取 消</el-button>
                <el-button size="small" type="primary" @click="save">保 存</el-button>
            </div>
        </el-dialog>

        <!--渲染html文本的方式-->
        <el-dialog title="内容查看" :visible.sync="richTextDialogVisible" :close-on-click-modal="false" destroy-on-close>
            <div class="w-e-text" v-html="this.viewContent"></div>
        </el-dialog>


    </div>
</template>


<script>
    /*引入request*/
    import request from "@/utils/request";
    import E from 'wangeditor';

    export default {
        data() {
            return {
                editor: null,/*定义编辑器*/
                viewContent:null,
                richTextDialogVisible:false,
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

            // 点击新增按钮点击事件调用,打开模态框并清空数据
            add() {
                this.form = {};
                this.dialogVisible = true;

                this.initWangEditor(''); //每次点击新增按钮，都清空编辑器文本内容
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

                this.initWangEditor(row.content || '');//回显编辑器内容，获取当前对象的content作为参数执行初始化编辑器即可。
            },
            //新增保存按钮事件调用，id为空
            //判断id是否为空，为空则走新增接口，如果有id则走编辑接口
            save() {

                this.form.content = this.editor.txt.html();/*从编辑器拿数据到content*/

                if (!this.form.id) { //id为空，走新增接口
                    request.post("/notices", this.form).then(res => { //post请求把form对象传到后端，后端写逻辑把form存到数据库里
                        if (res.code === '0') { //如果接口调用成功，则把模态框关闭，重新加载一下数据库的数据
                            this.$notify.success("新增成功");
                            this.dialogVisible = false;
                            this.load();
                        } else {
                            this.$notify.error(res.msg); // 如果不成功，返回报错信息
                        }
                    })
                } else {
                    request.post("/notices/edit", this.form).then(res => { //post请求把form对象传到后端，后端写逻辑把form存到数据库里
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
                request.delete("/notices/" + id).then(res => {
                    if (res.code === '0') {
                        this.$notify.success('删除成功');
                        this.load();
                    } else {
                        this.$notify.error(res.msg);
                    }
                });
            },


            // 初始化编辑器
            initWangEditor(content) { //用户输入的文本作为参数传进函数。
                this.$nextTick(() => { //1.dom元素加载好后，先判断editor是否已经完成初始化，如果已经完成初始化，那么把editor销毁，清空。
                    if (this.editor){
                        this.editor.destroy();
                        this.editor = null;/*保证每次初始化前为空*/
                    }
                    this.editor = new E('#editor') //2.新建一个editor，赋值给我们一开始定义的editor，并渲染在iD为#editor的元素里
                    this.editor.config.placeholder = '请输入公告内容' // 配置编辑器默认展示的文本
                    this.editor.config.uploadFileName = 'file' //配置编辑器文件上传的名称
                    this.editor.config.uploadImgServer = 'http://localhost:9090/files/wang/upload'  //配置编辑器文件上传的接口
                    this.editor.create() //执行创建编辑器
                    setTimeout(() => { //延时函数，这里没有设置延时时间，即为实时获取编辑器的文本给到this.editor.txt.html()。
                        this.editor.txt.html(content)
                    })

                })
            },

            //后端渲染富文本
            initEditorView(content) {
                //将content赋值给viewContent变量
                this.viewContent = content;
                //打开模态框
                this.richTextDialogVisible = true;
            },

            /*调用接口获取数据*/
            load() {
                request.post("/notices/page?pageNum=" + this.pageNum, this.search).then(res => {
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