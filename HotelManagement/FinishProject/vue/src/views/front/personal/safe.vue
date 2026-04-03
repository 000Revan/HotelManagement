<template>
  <div class="content">
    <el-card shadow="hover" class="card-container">
      <div slot="header" class="clearfix header-container">
        <h2 class="title"><i class="el-icon-lock"></i> 账号安全</h2>
      </div>

      <div class="info-container">
        <el-descriptions :column="1" border class="descriptions-container">
          <el-descriptions-item label="我的账号" label-class-name="desc-label">
            <el-tag type="info">{{userData.userName}}</el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="我的密码" label-class-name="desc-label">
            <el-tag type="danger">••••••••</el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="我的年龄" label-class-name="desc-label">
            <el-tag>{{userData.age}}</el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="我的性别" label-class-name="desc-label">
            <el-tag :type="userData.gender === '男' ? 'primary' : 'danger'">{{userData.gender}}</el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="我的手机" label-class-name="desc-label">
            <el-tag type="warning">{{userData.phone}}</el-tag>
          </el-descriptions-item>
          <el-descriptions-item label="我的邮箱" label-class-name="desc-label">
            <el-tag type="success">{{userData.email}}</el-tag>
          </el-descriptions-item>
        </el-descriptions>
      </div>

      <div class="button-container">
        <el-button type="primary" icon="el-icon-edit" @click="edit" round>修改资料</el-button>
        <el-button type="info" icon="el-icon-refresh" @click="load" round>刷新数据</el-button>
      </div>
    </el-card>

    <el-dialog title="编辑个人信息" :visible.sync="dialogVisible" width="40%" center>
      <el-form :model="form" label-position="right" label-width="100px" class="dialog-form">
        <el-form-item label="用户名" prop="userName">
          <el-input v-model="form.userName" placeholder="请输入用户名" prefix-icon="el-icon-user"></el-input>
        </el-form-item>
        <el-form-item label="密码" prop="password">
          <el-input v-model="form.password" placeholder="请输入密码" show-password prefix-icon="el-icon-lock"></el-input>
        </el-form-item>
        <el-form-item label="性别" prop="gender">
          <el-radio-group v-model="form.gender">
            <el-radio-button label="男"></el-radio-button>
            <el-radio-button label="女"></el-radio-button>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="年龄" prop="age">
          <el-input-number v-model="form.age" :min="1" :max="120" controls-position="right"></el-input-number>
        </el-form-item>
        <el-form-item label="电话" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入手机号" prefix-icon="el-icon-mobile-phone"></el-input>
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="form.email" placeholder="请输入邮箱" prefix-icon="el-icon-message"></el-input>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogVisible = false" icon="el-icon-close">取 消</el-button>
        <el-button type="primary" @click="save" icon="el-icon-check">保 存</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import request from "@/utils/request";
import {getUserId} from "@/services/auth";

export default {
  name: "safe",
  data() {
    return {
      form: {},
      dialogVisible: false,
      userData: [],
      user: JSON.parse(localStorage.getItem("user") || "{}"),
    }
  },
  created() {
    this.load();
  },
  methods: {
    edit() {
      this.form = JSON.parse(JSON.stringify(this.userData));
      this.dialogVisible = true;
    },
    save() {
      request.post("/user/edit", this.form).then(res => {
        if (res.code === '0') {
          this.$message.success("修改成功");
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
          this.$message.success("数据已刷新");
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
  padding: 20px;
  background: #f5f7fa;
  height: 600px;
}

.card-container {
  border-radius: 8px;
  border: 1px solid #ebeef5;
  box-shadow: 0 2px 12px 0 rgba(0, 0, 0, 0.05);
}

.header-container {
  border-bottom: 1px solid #e6ebf5;
  padding: 15px 20px;
}

.title {
  margin: 0;
  font-size: 20px;
  font-weight: 600;
  color: #409EFF;
  display: flex;
  align-items: center;
}

.title i {
  margin-right: 10px;
}

.info-container {
  margin: 20px 0;
  padding: 0 10px;
}

.descriptions-container {
  border-radius: 8px;
  overflow: hidden;
}

.button-container {
  margin-top: 30px;
  text-align: center;
}

.dialog-form {
  padding: 0 20px;
}

.dialog-footer {
  text-align: center;
}

::v-deep .desc-label {
  width: 120px;
  font-weight: 600;
  color: #606266;
  background: #f8f9fa !important;
}

.el-tag {
  font-size: 14px;
  padding: 0 10px;
  height: 32px;
  line-height: 32px;
}
</style>