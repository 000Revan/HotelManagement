<template>
  <div class="all">
    <!-- 房型标题,面积，入住人数 -->
    <el-card class="section" shadow="hover">
      <div class="title-container">
        <!-- 标题和按钮（左右分布） -->
        <div class="title-row">
          <h2 class="room-type-title">{{ typeData.typeName }}</h2>
          <el-button type="primary" round class="booking-btn" @click="booking">立即预定</el-button>
        </div>

        <!-- 面积和入住人数（横向分布） -->
        <div class="info-row">
          <div class="room-info"><i class="el-icon-office-building"></i> 面积：{{ typeData.area }}㎡</div>
          <div class="room-info"><i class="el-icon-user"></i> 最多入住：{{ typeData.maxGuest }}人</div>
        </div>
      </div>
    </el-card>

    <!-- 房型图片   -->
    <el-card class="section" shadow="hover">
      <div class="image-container">
        <!-- 使用 Element UI 的图片组件，支持懒加载和错误处理 -->
        <el-image
            :src="typeData.roomImage"
            fit="cover"
            class="room-image"
            v-if="typeData.roomImage">
          <div slot="error" class="image-slot">
            <i class="el-icon-picture-outline"></i>
          </div>
        </el-image>
        <!-- 无图片时的占位符 -->
        <div v-else class="image-placeholder">
          <i class="el-icon-picture-outline"></i>
          <span>暂无图片</span>
        </div>
      </div>
    </el-card>

    <!--房型价格，房型描述-->
    <el-card class="section" shadow="hover">
      <div class="price-description-container">
        <!-- 价格区域（左侧） -->
        <div class="price-section">
          <div class="price-label">基准价格</div>
          <div class="price-value">
            <span class="price-amount">￥{{ typeData.price }}</span>
            <span class="price-unit">/晚</span>
          </div>
        </div>

        <!-- 描述区域（右侧） -->
        <div class="description-section">
          <div class="bed-type"><strong>{{ typeData.bedType }}</strong></div>
          <div class="room-description">{{ typeData.description }}</div>
        </div>
      </div>
    </el-card>


    <el-card id="section3" class="section">
      <div class="section-in">
        <!--        评论样式-->
        <div class="detail-title">评论信息</div>
        <!--        首条评论框-->
        <div class="detail-comment">
          <div style="margin-bottom: 50px">
            <el-input type="textarea" placeholder="请输入内容" v-model="content" rows="4"></el-input>
            <div style="margin-top: 10px; text-align: right">
              <el-button type="primary" @click="submit(0,content)">提 交</el-button>
            </div>
          </div>
          <!--          评论列表-->
          <div>
            <el-row v-for="(item, index) in comments" :key="item.id || index" style="margin-bottom: 10px">
              <el-col :span="3" style="display: flex; align-items: center;">
                <img :src="item.avatar" style="width: 50px; height: 50px; border-radius: 50%;">
                <div style="margin-left: 10px; flex: 1" class="overflowShow">{{item.userName}}</div>
              </el-col>
              <el-col :span="21">
                <el-row>
                  <el-col :span="18" style="height: 50px; line-height: 50px">{{item.content}}</el-col>
                  <el-col :span="6" style="height: 50px; line-height: 50px; text-align: right">{{item.time}}</el-col>
                </el-row>
                <el-row :span="3" style="margin-top: 20px" v-for="(child, childIndex) in item.children" :key="child.id || childIndex">
                  <el-col :span="5" style="display: flex; align-items: center;">
                    <img :src="child.avatar" style="width: 50px; height: 50px; border-radius: 50%;">
                    <div style="margin-left: 10px; flex: 1" class="overflowShow">{{child.userName}} 回复：</div>
                  </el-col>
                  <el-col :span="14" style="height: 50px; line-height: 50px">{{child.content}}</el-col>
                  <el-col :span="5" style="height: 50px; line-height: 50px; text-align: right">{{child.time}}</el-col>
                </el-row>

                <el-row :span="3" style="margin-top: 20px">
                  <el-col :span="15">
                    <el-input v-model="item.reply"></el-input>
                  </el-col>
                  <el-col :span="4" style="margin-left: 10px">
                    <el-button type="primary" @click="submit(item.id, item.reply)">回复</el-button>
                  </el-col>
                </el-row>
              </el-col>
            </el-row>
          </div>
        </div>
      </div>
    </el-card>

    <!--模态框-->
    <!--新增按钮-->
    <el-dialog title="请确认信息" :visible.sync="dialogVisible" width="30%">
      <el-form :model="form" label-width="100px" style="padding-right: 40px">
        <!-- 房间类型信息展示区 -->
        <div class="title-container">
          <div class="title-row">
            <h2 class="room-type-title" style="margin-left: 35px;">{{ typeData.typeName }}</h2>
          </div>
          <div class="info-row">
            <div class="room-info"><i class="el-icon-office-building" style="margin-left: 20px"></i> 面积：{{ typeData.area }}㎡</div>
            <div class="room-info"><i class="el-icon-user"></i> 每间最多入住：{{ typeData.maxGuest }}人</div>
          </div>
        </div>

        <!--        &lt;!&ndash; 房间数量选择 &ndash;&gt;
                <el-form-item label="房间数量">
                  <el-input-number
                      v-model="num"
                      @change="calculateTotal"
                      :min="1"
                      :max="10"
                  ></el-input-number>
                </el-form-item>-->

        <!-- 预定时间选择 -->
        <el-form-item label="预定时间">
          <el-date-picker
              v-model="bookingTimes"
              type="daterange"
              range-separator="-"
              start-placeholder="开始日期"
              end-placeholder="结束日期"
              @change="calculateTotal"
          ></el-date-picker>
        </el-form-item>

        <!-- 备注信息 -->
        <el-form-item label="备注">
          <el-input type="textarea" v-model="form.textarea"></el-input>
        </el-form-item>
      </el-form>

      <!-- 底部结算和操作区域 -->
      <div slot="footer" class="dialog-footer">
        <div class="total-section">
          <span class="total-label">总计金额：</span>
          <span class="total-amount">{{ settlement || typeData.price }}元</span>
        </div>
        <div class="action-buttons">
          <el-button size="small" @click="dialogVisible = false">取 消</el-button>
          <el-button size="small" type="primary" @click="save">提交订单</el-button>
        </div>
      </div>
    </el-dialog>

  </div>
</template>

<script>
import request from "@/utils/request";
import {getUserId} from "@/services/auth"; // 导入封装的方法

export default {
  name: "Booking",
  data() {
    return {
      user: JSON.parse(localStorage.getItem("user") || '{}'),
      form: {
        userId: {},
        typeId: {},
        roomId: {},
        dayStart: {},
        dayEnd: {},
        days: {},
        settlement: {},
        textarea: '',


        // 备注信息
      },/*承接用户新增输入的数据*/
      dialogVisible: false,/*新增模态框*/
      input: '',
      pageNum: 1,
      typeData: [],
      settlement: 0,
      /*num:1,*/
      bookingTimes: [],
      textarea: '',
      typeId:'',
      content:'',
      comments:[], // 父评论的集合
    };
  },
  created() {
    const typeId = this.$route.params.typeId; // 获取传递的 typeId
    /*console.log("接收到的 typeId:", typeId);*/
    this.form.typeId = typeId;
    this.typeId=typeId;
    this.loadByTypeId(typeId);
    this.loadComment();
  },
  methods: {
    // 计算总金额
    calculateTotal() {
      if (this.bookingTimes && this.bookingTimes.length === 2) {
        const start = new Date(this.bookingTimes[0]);
        const end = new Date(this.bookingTimes[1]);
        const diffDays = Math.ceil((end - start) / (86400000)) || 1;
        /*this.settlement = this.num * diffDays * this.typeData.price;*/
        this.settlement = diffDays * this.typeData.price;
        // 确保日期格式正确
        this.form.dayStart = this.formatDate(start);
        this.form.dayEnd = this.formatDate(end);
        this.form.days = diffDays;
        this.form.settlement = this.settlement;
        this.form.userId = getUserId();
      } else {
        /*this.settlement = this.num * this.typeData.price;*/
        this.settlement = this.typeData.price;
      }
    },
    // 新增日期格式化方法
    formatDate(date) {
      return date.toISOString().split('T')[0]; // 格式化为YYYY-MM-DD
    },

    // 打开对话框时初始化
    booking() {
      // 查询该房型下所有状态为"空闲"的房间，按roomId排序
      request.post("/room/available/" +this.form.typeId).then(res => {
        if (res.code === '0' && res.data.length > 0) {
          // 将第一个可用房间的roomId加入form
          this.form.roomId = res.data[0].roomId;
          this.dialogVisible = true;
          // 重置其他表单值
          this.bookingTimes = [];
          this.textarea = '';
          this.settlement = this.typeData.price;
        } else {
          this.$notify.error(res.msg);
        }
      });
    },

    save() {
      console.log("返回的form值:", this.form);
      request.post("/orders",this.form).then(res => { //post请求把form对象传到后端，后端写逻辑把form存到数据库里
        if (res.code === '0') { //如果接口调用成功，则把模态框关闭，重新加载一下数据库的数据
          this.$notify.success("新增成功");
          this.dialogVisible = false;
          return request.post(`/room/updateStatus/${this.form.roomId}/已入住`);
        } else {
          this.$notify.error(res.msg); // 如果不成功，返回报错信息
        }
      })
    },
    /*调用接口根据typeId获取房型数据*/
    loadByTypeId(typeId) {
      request.post("/roomtype/" + typeId).then(res => {
        if (res.code === '0') {
          this.typeData = res.data;
        } else {
          this.$notify.error(res.msg);
        }
      });
    },

    //提交评论
    submit(commentId, content) {
      // 1.校验评论是否为空，如果为空return
      if (!content) {
        this.$notify.warning("请输入内容")
        return
      }
      // 2.定义一个临时对象，把我们想要传的值放到该data对象里
      let data = {content: content, userId: this.user.id, role: this.user.role, commentId: commentId, typeId: this.typeId,typeName: this.typeData.typeName}
      console.log("评论数据",data);
      request.post("/comment", data).then(res => {
        if (res.code ==='0') { //3.调接口，把data传到后端
          this.$notify.success("评论成功")
          this.loadComment(); //4.评论成功后，重新加载评论数据
          this.content = "" //5.清空输入框
        } else {
          this.$notify.error(res.msg)
        }
      })
    },

    //加载评论
    loadComment() {
      request.get('/comment/'+ this.typeId).then(res => {
        if (res.code === '0') {
          this.comments = res.data
          console.log("返回评论数据",this.comments);
        } else {
          this.$notify.error(res.msg)
        }
      })
    },

  }
};
</script>

<style scoped>
@import "@/assets/booking.css";

</style>