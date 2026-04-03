<template>
    <div class="login-container" style="display: flex; align-items: center; justify-content: center; height: 100vh;">
        <!-- 左侧部分 -->
        <div class="left-image" style="flex: 1;"></div>

        <!-- 右侧注册栏 -->
        <div class="right-form"
             style="flex: 1; padding: 40px; display: flex; justify-content: center; align-items: center; height: 100%; background-color: transparent; border-radius: 0 10px 10px 0;">
            <div style="display: flex">
                <el-form style="width: 100%; max-width: 450px;"> <!-- 增加 max-width 以适应不同屏幕 -->

                    <el-form-item class="form-box" style="padding-top: 20px;border-radius: 10px">

                        <h2 style="color: white; margin-top: auto; text-align: center">
                            新用户注册
                        </h2>

                        <el-form-item>
                            <el-input style="margin-bottom: 15px;" size="large" prefix-icon="el-icon-s-custom"
                                      placeholder="请输入用户名" v-model="form.userName"></el-input>
                        </el-form-item>
                        <el-form-item>
                            <el-input style="margin-bottom: 15px" size="large" show-password prefix-icon="el-icon-key"
                                      placeholder="请输入密码" v-model="form.password"></el-input>
                        </el-form-item>
                        <el-form-item>
                            <el-input style="margin-bottom: 15px" size="large" show-password prefix-icon="el-icon-key"
                                      placeholder="请输入确认密码" v-model="form.repassword"></el-input>
                        </el-form-item>
                        <el-form-item>
                            <el-input style="margin-bottom: 15px" size="large" prefix-icon="el-icon-phone"
                                      placeholder="请输入手机号" v-model="form.phone"></el-input>
                        </el-form-item>
                        <el-form-item>
                            <el-input style="margin-bottom: 15px" size="large" prefix-icon="el-icon-message"
                                      placeholder="请输入邮箱（可不填）" v-model="form.email"></el-input>
                        </el-form-item>

                        <el-form-item>
                            <el-select style="width: 100%;margin-bottom: 15px" size="large" placeholder="请选择角色"
                                       v-model="form.role">
                                <el-option value="2" label="用户"></el-option>
                            </el-select>
                        </el-form-item>
                        <el-form-item>
                            <el-button
                                    style="width: 100%;height: 50px;background-color: #17bb94;border-color: #17bb94;color:white"
                                    size="large" @click="register">注册
                            </el-button>
                            <div style="display: flex">
                                <p style="margin-top: auto; margin-bottom: auto; color: white">已有账号？</p>
                                <a href="javascript:void(0)" @click="navLogin" >返回登录</a>
                            </div>
                        </el-form-item>
                    </el-form-item>
                </el-form>
            </div>
        </div>
    </div>
</template>


<script>

    import request from "@/utils/request";

    export default {
        name: "Register",
        data() {
            return {
                form: {}
            }
        },
        // 页面加载的时候，做一些事情，在created里面
        created() {
        },
        // 定义一些页面上控件出发的事件调用的方法
        methods: {
            //注册方法
            register() {
                //如果用户名为空
                if (!this.form.userName) {
                    this.$notify.error("用户名不能为空")
                    return
                }
                //如果密码为空
                if (!this.form.password) {
                    this.$notify.error("密码不能为空")
                    return
                }
                //如果确认密码不相同
                if (this.form.password !== this.form.repassword) {
                    this.$notify.error("两次输入密码不一致")
                    return
                }
                //如果角色为空
                if (!this.form.role) {
                    this.$notify.error("角色不能为空")
                    return
                }
                //如果手机号为空
                if (!this.form.phone) {
                    this.$notify.error("手机号不能为空")
                    return
                }
                //调用后台注册接口
                request.post("account/register", this.form).then(res => {
                    if (res.code === '0') {
                        this.$notify.success("注册成功");
                        this.$router.push("/login");
                    } else {
                        this.$notify.error(res.msg);
                    }
                })
            },
            //登录跳转
            navLogin() {
                this.$router.push("/login")
            }
        }
    }
</script>
<style scoped>
    .login-container {
        height: 100vh;
        overflow: hidden;
        background-image: url("@/assets/background2.jpg");
        background-size: cover;
        background-position: center;
        background-repeat: no-repeat;
        display: flex;
        align-items: center;
        justify-content: center;
    }

    .form-box {
        width: 300px;
        padding: 20px 40px;
        border-radius: 2px;
        background-color: rgb(0, 0, 0, 0.5);
        opacity: 1;
    }

    /deep/ .el-form-item {
        margin-bottom: 5px;
    }

    /deep/ .el-input__inner {
        border-color: #ccc !important;
        border-radius: 2px;
        background-color: #ffffff !important;
        color: #333;
    }

    /deep/ .el-input__icon {
        color: #666;
    }

    a {
        text-decoration: none;
        color: #17bb94;
        font-weight: bold;
    }

</style>