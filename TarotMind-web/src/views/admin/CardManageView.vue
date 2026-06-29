<template>
  <div class="card-manage-container">
    <!-- 搜索筛选区域 -->
    <el-card class="search-card" shadow="hover">
      <el-form :model="searchForm" inline class="search-form">
        <el-form-item label="关键词">
          <el-input
            v-model="searchForm.keyword"
            placeholder="中文名/英文名"
            clearable
            prefix-icon="Search"
            @keyup.enter="handleSearch"
          />
        </el-form-item>

        <el-form-item label="牌类型">
          <el-select v-model="searchForm.type" placeholder="请选择" clearable>
            <el-option label="大阿尔卡纳" value="大阿尔卡纳" />
            <el-option label="小阿尔卡纳" value="小阿尔卡纳" />
          </el-select>
        </el-form-item>

        <el-form-item label="所属牌组">
          <el-select v-model="searchForm.suit" placeholder="请选择" clearable>
            <el-option label="权杖" value="权杖" />
            <el-option label="圣杯" value="圣杯" />
            <el-option label="宝剑" value="宝剑" />
            <el-option label="星币" value="星币" />
          </el-select>
        </el-form-item>

        <el-form-item>
          <el-button type="primary" icon="Search" @click="handleSearch">查询</el-button>
          <el-button icon="Refresh" @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 数据表格区域 -->
    <el-card class="table-card" shadow="hover">
      <template #header>
        <div class="card-header">
          <span class="title">🃏 塔罗牌列表</span>
          <el-button type="primary" icon="Plus" @click="handleAdd">新增塔罗牌</el-button>
        </div>
      </template>

      <el-table
        :data="tableData"
        v-loading="loading"
        border
        stripe
        style="width: 100%"
        :header-cell-style="{ background: '#1a1f3a', color: '#da70d6' }"
        :row-style="{ background: 'rgba(26, 31, 58, 0.5)' }"
      >
        <el-table-column prop="id" label="ID" width="80" align="center" />

        <el-table-column label="图片" width="100" align="center">
          <template #default="{ row }">
            <el-image
              v-if="row.imageUrl"
              :src="row.imageUrl"
              :preview-src-list="[row.imageUrl]"
              fit="cover"
              style="width: 60px; height: 80px; border-radius: 8px;"
              preview-teleported
            >
              <template #error>
                <div class="image-slot">
                  <el-icon :size="30"><Picture /></el-icon>
                </div>
              </template>
            </el-image>
            <el-icon v-else :size="30" color="#666"><Picture /></el-icon>
          </template>
        </el-table-column>

        <el-table-column prop="nameCn" label="中文名称" min-width="120" show-overflow-tooltip />
        <el-table-column prop="nameEn" label="英文名称" min-width="140" show-overflow-tooltip />

        <el-table-column prop="type" label="类型" width="120" align="center">
          <template #default="{ row }">
            <el-tag :type="row.type === '大阿尔卡纳' ? 'danger' : 'warning'" effect="dark">
              {{ row.type }}
            </el-tag>
          </template>
        </el-table-column>

        <el-table-column prop="suit" label="牌组" width="100" align="center">
          <template #default="{ row }">
            <el-tag v-if="row.suit" type="info" effect="plain">{{ row.suit }}</el-tag>
            <span v-else>-</span>
          </template>
        </el-table-column>

        <el-table-column prop="numberNo" label="序号" width="80" align="center" />

        <el-table-column prop="keywords" label="关键词" min-width="150" show-overflow-tooltip />

        <el-table-column label="操作" width="200" align="center" fixed="right">
          <template #default="{ row }">
            <el-button type="primary" link icon="Edit" @click="handleEdit(row)">编辑</el-button>
            <el-button type="danger" link icon="Delete" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination-wrapper">
        <el-pagination
          v-model:current-page="pagination.pageNum"
          v-model:page-size="pagination.pageSize"
          :page-sizes="[10, 20, 50, 100]"
          :total="pagination.total"
          layout="total, sizes, prev, pager, next, jumper"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
          background
        />
      </div>
    </el-card>

    <!-- 新增/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="700px"
      destroy-on-close
      :close-on-click-modal="false"
      class="card-dialog"
    >
      <el-form
        ref="formRef"
        :model="formData"
        :rules="formRules"
        label-width="100px"
        label-position="right"
      >
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="中文名称" prop="nameCn">
              <el-input v-model="formData.nameCn" placeholder="请输入中文名称" />
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="英文名称" prop="nameEn">
              <el-input v-model="formData.nameEn" placeholder="请输入英文名称" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="牌类型" prop="type">
              <el-select v-model="formData.type" placeholder="请选择牌类型" style="width: 100%">
                <el-option label="大阿尔卡纳" value="大阿尔卡纳" />
                <el-option label="小阿尔卡纳" value="小阿尔卡纳" />
              </el-select>
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="所属牌组" prop="suit">
              <el-select v-model="formData.suit" placeholder="请选择牌组" style="width: 100%" clearable>
                <el-option label="权杖" value="权杖" />
                <el-option label="圣杯" value="圣杯" />
                <el-option label="宝剑" value="宝剑" />
                <el-option label="星币" value="星币" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>

        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="牌序号" prop="numberNo">
              <el-input-number v-model="formData.numberNo" :min="0" :max="78" style="width: 100%" />
            </el-form-item>
          </el-col>

          <el-col :span="12">
            <el-form-item label="图片URL" prop="imageUrl">
              <el-input v-model="formData.imageUrl" placeholder="请输入图片地址" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-form-item label="正位含义" prop="uprightMeaning">
          <el-input
            v-model="formData.uprightMeaning"
            type="textarea"
            :rows="3"
            placeholder="请输入正位含义"
          />
        </el-form-item>

        <el-form-item label="逆位含义" prop="reversedMeaning">
          <el-input
            v-model="formData.reversedMeaning"
            type="textarea"
            :rows="3"
            placeholder="请输入逆位含义"
          />
        </el-form-item>

        <el-form-item label="关键词" prop="keywords">
          <el-input
            v-model="formData.keywords"
            placeholder="多个关键词用逗号分隔"
          />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" :loading="submitLoading" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Picture } from '@element-plus/icons-vue'
import { getCardList, addCard, updateCard, deleteCard } from '@/api/card'

const loading = ref(false)
const submitLoading = ref(false)
const tableData = ref([])
const dialogVisible = ref(false)
const dialogType = ref('add')
const formRef = ref(null)

// 搜索表单
const searchForm = reactive({
  keyword: '',
  type: '',
  suit: ''
})

// 分页
const pagination = reactive({
  pageNum: 1,
  pageSize: 10,
  total: 0
})

// 表单数据
const formData = reactive({
  id: null,
  nameCn: '',
  nameEn: '',
  type: '',
  suit: '',
  numberNo: 0,
  uprightMeaning: '',
  reversedMeaning: '',
  keywords: '',
  imageUrl: ''
})

// 表单验证规则
const formRules = {
  nameCn: [
    { required: true, message: '请输入中文名称', trigger: 'blur' }
  ],
  nameEn: [
    { required: true, message: '请输入英文名称', trigger: 'blur' }
  ],
  type: [
    { required: true, message: '请选择牌类型', trigger: 'change' }
  ],
  numberNo: [
    { required: true, message: '请输入牌序号', trigger: 'blur' }
  ]
}

// 对话框标题
const dialogTitle = computed(() => dialogType.value === 'add' ? '新增塔罗牌' : '编辑塔罗牌')

// 获取列表数据
async function fetchData() {
  loading.value = true
  try {
    const params = {
      pageNum: pagination.pageNum,
      pageSize: pagination.pageSize,
      ...searchForm
    }

    const res = await getCardList(params)

    if (res.code === 200) {
      tableData.value = res.data.records || []
      pagination.total = res.data.total || 0
    }
  } catch (error) {
    console.error('获取塔罗牌列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 搜索
function handleSearch() {
  pagination.pageNum = 1
  fetchData()
}

// 重置
function handleReset() {
  Object.assign(searchForm, {
    keyword: '',
    type: '',
    suit: ''
  })
  pagination.pageNum = 1
  fetchData()
}

// 分页大小改变
function handleSizeChange(val) {
  pagination.pageSize = val
  pagination.pageNum = 1
  fetchData()
}

// 页码改变
function handleCurrentChange(val) {
  pagination.pageNum = val
  fetchData()
}

// 重置表单
function resetForm() {
  Object.assign(formData, {
    id: null,
    nameCn: '',
    nameEn: '',
    type: '',
    suit: '',
    numberNo: 0,
    uprightMeaning: '',
    reversedMeaning: '',
    keywords: '',
    imageUrl: ''
  })
}

// 新增
function handleAdd() {
  dialogType.value = 'add'
  resetForm()
  dialogVisible.value = true
}

// 编辑
function handleEdit(row) {
  dialogType.value = 'edit'
  resetForm()

  Object.assign(formData, {
    id: row.id,
    nameCn: row.nameCn,
    nameEn: row.nameEn,
    type: row.type,
    suit: row.suit || '',
    numberNo: row.numberNo,
    uprightMeaning: row.uprightMeaning || '',
    reversedMeaning: row.reversedMeaning || '',
    keywords: row.keywords || '',
    imageUrl: row.imageUrl || ''
  })

  dialogVisible.value = true
}

// 提交表单
async function handleSubmit() {
  if (!formRef.value) return

  await formRef.value.validate(async (valid) => {
    if (!valid) return

    submitLoading.value = true
    try {
      if (dialogType.value === 'add') {
        await addCard(formData)
        ElMessage.success('✨ 塔罗牌添加成功')
      } else {
        await updateCard(formData)
        ElMessage.success('🎴 塔罗牌更新成功')
      }

      dialogVisible.value = false
      fetchData()
    } catch (error) {
      console.error('提交失败:', error)
    } finally {
      submitLoading.value = false
    }
  })
}

// 删除
async function handleDelete(row) {
  try {
    await ElMessageBox.confirm(
      `确定要删除塔罗牌「${row.nameCn}」吗？此操作不可恢复！`,
      '⚠️ 删除确认',
      {
        confirmButtonText: '确定删除',
        cancelButtonText: '取消',
        type: 'warning',
        confirmButtonClass: 'el-button--danger'
      }
    )

    await deleteCard(row.id)
    ElMessage.success('🗑️ 删除成功')

    // 如果当前页只有一条数据，回到上一页
    if (tableData.value.length === 1 && pagination.pageNum > 1) {
      pagination.pageNum--
    }

    fetchData()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
    }
  }
}

// 初始化加载数据
onMounted(() => {
  fetchData()
})
</script>

<style lang="scss" scoped>
.card-manage-container {
  .search-card {
    margin-bottom: 20px;
    background: rgba(15, 10, 40, 0.9);
    border: 1px solid rgba(138, 43, 226, 0.2);

    :deep(.el-card__body) {
      padding: 20px;
    }

    .search-form {
      .el-form-item {
        margin-bottom: 0;
        margin-right: 20px;

        &:last-child {
          margin-right: 0;
        }
      }

      :deep(.el-input__wrapper),
      :deep(.el-select .el-input__wrapper) {
        background: rgba(138, 43, 226, 0.08);
        border-color: rgba(186, 85, 211, 0.4);
        box-shadow: none;

        &:hover,
        &.is-focus {
          border-color: #da70d6;
        }
      }

      :deep(.el-input__inner) {
        color: #e6e6fa;

        &::placeholder {
          color: rgba(230, 230, 250, 0.4);
        }
      }
    }
  }

  .table-card {
    background: rgba(15, 10, 40, 0.9);
    border: 1px solid rgba(138, 43, 226, 0.2);

    .card-header {
      display: flex;
      justify-content: space-between;
      align-items: center;

      .title {
        font-size: 18px;
        font-weight: bold;
        color: #da70d6;
      }
    }

    :deep(.el-table) {
      --el-table-border-color: rgba(138, 43, 226, 0.2);
      --el-table-header-bg-color: rgba(26, 31, 58, 0.8);
      --el-table-row-hover-bg-color: rgba(138, 43, 226, 0.1);
      --el-table-text-color: #e6e6fa;
      --el-table-header-text-color: #da70d6;

      th.el-table__cell {
        background: var(--el-table-header-bg-color) !important;
      }
    }

    .pagination-wrapper {
      display: flex;
      justify-content: flex-end;
      margin-top: 20px;
      padding-top: 20px;
      border-top: 1px solid rgba(138, 43, 226, 0.1);

      :deep(.el-pagination) {
        --el-pagination-bg-color: transparent;
        --el-pagination-text-color: #b19cd9;
        --el-pagination-button-bg-color: rgba(138, 43, 226, 0.1);
        --el-pagination-hover-color: #da70d6;

        .el-pager li {
          background: rgba(138, 43, 226, 0.08);
          color: #b19cd9;

          &.is-active,
          &:hover {
            color: #da70d6;
            background: rgba(138, 43, 226, 0.2);
          }
        }
      }
    }
  }

  .image-slot {
    display: flex;
    justify-content: center;
    align-items: center;
    width: 100%;
    height: 100%;
    background: rgba(138, 43, 226, 0.05);
    color: #666;
  }
}
</style>

<style lang="scss">
.card-dialog {
  .el-dialog {
    background: linear-gradient(135deg, rgba(15, 10, 40, 0.98), rgba(26, 31, 58, 0.98));
    border: 1px solid rgba(138, 43, 226, 0.3);
    border-radius: 16px;
    box-shadow: 0 0 40px rgba(138, 43, 226, 0.3);

    .el-dialog__header {
      border-bottom: 1px solid rgba(138, 43, 226, 0.2);
      padding: 20px 24px;

      .el-dialog__title {
        color: #da70d6;
        font-size: 20px;
        font-weight: bold;
      }

      .el-dialog__headerbtn {
        .el-dialog__close {
          color: #b19cd9;
          font-size: 18px;

          &:hover {
            color: #da70d6;
          }
        }
      }
    }

    .el-dialog__body {
      padding: 24px;
    }

    .el-dialog__footer {
      border-top: 1px solid rgba(138, 43, 226, 0.2);
      padding: 16px 24px;
    }

    .el-form-item__label {
      color: #b19cd9;
      font-weight: 600;
    }

    .el-input__wrapper {
      background: rgba(138, 43, 226, 0.08);
      border-color: rgba(186, 85, 211, 0.4);
      box-shadow: none;

      &:hover,
      &.is-focus {
        border-color: #da70d6;
        box-shadow: 0 0 12px rgba(218, 112, 214, 0.2);
      }
    }

    .el-input__inner {
      color: #e6e6fa;

      &::placeholder {
        color: rgba(230, 230, 250, 0.4);
      }
    }

    .el-textarea__inner {
      background: rgba(138, 43, 226, 0.08);
      border-color: rgba(186, 85, 211, 0.4);
      color: #e6e6fa;
      box-shadow: none;

      &:hover,
      &:focus {
        border-color: #da70d6;
        box-shadow: 0 0 12px rgba(218, 112, 214, 0.2);
      }

      &::placeholder {
        color: rgba(230, 230, 250, 0.4);
      }
    }

    .el-select {
      .el-input__wrapper {
        background: rgba(138, 43, 226, 0.08);
        border-color: rgba(186, 85, 211, 0.4);
      }
    }

    .el-form-item__error {
      color: #f56c6c;
    }
  }
}
</style>
