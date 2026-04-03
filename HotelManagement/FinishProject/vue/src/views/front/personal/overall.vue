<template>
  <div class="content">
    <h1 class="title">我的信息</h1>
    <div class="divider"></div>
    <div class="user-info">
      <img class="avatar" :src="userData.avatar" alt="用户头像" @click="avatar_change(userData.avatar)">
      <span class="username">{{ userData.userName }}</span>
    </div>

    <!-- 模态框 -->
    <el-dialog
        title="修改头像"
        :visible.sync="dialogVisible"
        width="500px"
        custom-class="avatar-dialog"
        :close-on-click-modal="false">
      <div class="dialog-content">
        <el-form :model="form" label-position="top">
          <el-form-item label="当前头像">
            <div class="current-avatar-container">
              <img :src="userData.avatar" class="current-avatar">
            </div>
          </el-form-item>
          <el-form-item label="上传新头像">
            <el-upload
                class="avatar-uploader"
                action="http://localhost:9090/files/upload"
                :show-file-list="false"
                :on-success="handleAvatarSuccess">
              <img v-if="form.avatar" :src="form.avatar" class="new-avatar">
              <div v-else class="uploader-placeholder">
                <i class="el-icon-plus avatar-uploader-icon"></i>
                <div class="uploader-text">点击上传</div>
              </div>
            </el-upload>
            <div class="upload-tip">支持JPG/PNG格式</div>
          </el-form-item>
        </el-form>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button size="small" @click="dialogVisible = false">取 消</el-button>
        <el-button size="small" type="primary" @click="save">保 存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {getUserId} from "@/services/auth";
import request from "@/utils/request";

export default {
  name: "overall",
  data() {
    return {
      form: {
        avatar:""
      },
      currentAvatar: "", // 存储当前头像
      dialogVisible: false,
      userData: {},
      user: JSON.parse(localStorage.getItem("user") || {}),
    }
  },
  created() {
    this.load();
  },
  methods: {
    avatar_change(avatar) {
      this.currentAvatar = avatar; // 存储当前头像
      this.form.avatar = "";      // 清空新头像（等待上传）
      this.dialogVisible = true;  // 打开弹窗
    },


    handleAvatarSuccess(res) {
      this.form.avatar = res.data;
    },

    save() {
      if (!this.form.avatar) {
        this.$message.warning('请先上传新头像');
        return;
      }
      // 构造包含用户ID和新头像URL的对象
      const updateData = {
        id: this.user.id,  // 确保这里传递的是当前用户的ID
        avatar: this.form.avatar
      };

      request.post("/user/editAvatar", updateData).then(res => {
        /*console.log("新头像",this.form.avatar)*/
        if (res.code === '0') {
          this.$message.success("头像修改成功");
          this.dialogVisible = false;
          this.load();
        } else {
          this.$message.error(res.msg);
        }
      })
    },

    load() {
      const userId = parseInt(getUserId());
      if (!userId) {
        this.$message.error("用户未登录或无效");
        return;
      }
      request.get("/user/" + userId).then(res => {
        if (res.code === '0') {
          this.userData = res.data;
        } else {
          this.$message.error(res.msg);
        }
      });
    },

    logout() {
      localStorage.removeItem("user");
      this.$router.push("/login");
    }
  }
}
</script>

<style scoped>
.content {
  padding: 40px;
  display: flex;
  min-height: 600px;
  flex-direction: column;
  align-items: center;
  background: linear-gradient(135deg, #f9f9ff 0%, #f0f2ff 100%);
  border-radius: 16px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.08);
}

.title {
  color: #3a3a72;
  margin-bottom: 24px;
  font-size: 28px;
  font-weight: 600;
  font-family: 'Noto Sans SC', sans-serif;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.05);
}

.divider {
  width: 80%;
  height: 1px;
  background: linear-gradient(to right, transparent, #d1d5ff, transparent);
  margin-bottom: 40px;
}

.user-info {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  gap: 30px;
  width: 100%;
  padding: 20px;
}

.avatar {
  width: 200px;
  height: 200px;
  border-radius: 50%;
  object-fit: cover;
  border: 4px solid #fff;
  box-shadow: 0 8px 24px rgba(58, 87, 182, 0.15);
  transition: transform 0.3s ease;
  cursor: pointer;
}

.avatar:hover {
  transform: scale(1.05);
}

.username {
  font-size: 26px;
  color: #3a3a72;
  font-weight: 700;
  font-family: 'Ma Shan Zheng', cursive, 'Noto Sans SC', sans-serif;
  letter-spacing: 1px;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.08);
  padding: 8px 24px;
  background: rgba(255, 255, 255, 0.7);
  border-radius: 50px;
  backdrop-filter: blur(4px);
}

/* 模态框样式 */
::v-deep .avatar-dialog {
  border-radius: 12px;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.15);
}

::v-deep .avatar-dialog .el-dialog__header {
  border-bottom: 1px solid #f0f0f0;
  padding: 20px;
}

::v-deep .avatar-dialog .el-dialog__title {
  font-size: 18px;
  color: #3a3a72;
  font-weight: 600;
}

.dialog-content {
  padding: 0 20px;
}

.current-avatar-container {
  display: flex;
  justify-content: center;
  margin-bottom: 20px;
}

.current-avatar {
  width: 120px;
  height: 120px;
  border-radius: 50%;
  object-fit: cover;
  border: 3px solid #f0f0f0;
}

::v-deep .avatar-uploader {
  display: block;
  text-align: center;
  margin: 0 auto;
}

::v-deep .avatar-uploader .el-upload {
  border: 2px dashed #d9d9d9;
  border-radius: 6px;
  cursor: pointer;
  position: relative;
  overflow: hidden;
  transition: all 0.3s;
  width: 150px;
  height: 150px;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #fafafa;
}

::v-deep .avatar-uploader .el-upload:hover {
  border-color: #409EFF;
}

.new-avatar {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.uploader-placeholder {
  display: flex;
  flex-direction: column;
  align-items: center;
  color: #8c939d;
}

.avatar-uploader-icon {
  font-size: 28px;
  margin-bottom: 8px;
}

.uploader-text {
  font-size: 14px;
}

.upload-tip {
  font-size: 12px;
  color: #999;
  text-align: center;
  margin-top: 10px;
}

.dialog-footer {
  text-align: center;
  padding: 15px 0;
  border-top: 1px solid #f0f0f0;
}

::v-deep .dialog-footer .el-button {
  min-width: 100px;
  padding: 10px 20px;
  border-radius: 6px;
}
</style>