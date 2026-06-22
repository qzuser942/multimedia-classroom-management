<template>
  <div id="app" :class="{ 'dark-mode': isDark }">
    <router-view />
  </div>
</template>

<script>
export default {
  name: 'App',
  computed: {
    isDark() {
      return this.$store.state.theme === 'dark'
    }
  }
}
</script>

<style>
/* ===== CSS 变量：白天模式（默认） ===== */
:root {
  --bg-primary: #f0f2f5;
  --bg-primary-gradient: linear-gradient(135deg, #e8ecf1 0%, #f0f2f5 100%);
  --bg-card: rgba(255, 255, 255, 0.72);
  --bg-card-hover: rgba(255, 255, 255, 0.88);
  --bg-header: rgba(255, 255, 255, 0.78);
  --bg-sidebar: rgba(48, 65, 86, 0.88);
  --bg-sidebar-hover: rgba(64, 158, 255, 0.15);
  --bg-dialog: rgba(255, 255, 255, 0.92);
  --bg-input: rgba(255, 255, 255, 0.65);

  --text-primary: #303133;
  --text-regular: #606266;
  --text-secondary: #909399;
  --text-sidebar: #bfcbd9;
  --text-sidebar-active: #409EFF;

  --border-color: rgba(0, 0, 0, 0.06);
  --border-light: rgba(0, 0, 0, 0.04);
  --divider-color: rgba(0, 0, 0, 0.06);

  --glass-bg: rgba(255, 255, 255, 0.55);
  --glass-bg-strong: rgba(255, 255, 255, 0.75);
  --glass-border: rgba(255, 255, 255, 0.35);
  --glass-shadow: 0 8px 32px rgba(0, 0, 0, 0.08);
  --glass-shadow-hover: 0 12px 40px rgba(0, 0, 0, 0.14);

  --accent-color: #409EFF;
  --accent-light: #66b1ff;
  --accent-bg: rgba(64, 158, 255, 0.08);

  --login-gradient: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  --stat-num-color: #409EFF;

  --table-stripe: rgba(64, 158, 255, 0.03);
  --table-hover: rgba(64, 158, 255, 0.06);

  transition: background 0.3s ease, color 0.3s ease;
}

/* ===== CSS 变量：黑夜模式 ===== */
.dark-mode {
  --bg-primary: #121826;
  --bg-primary-gradient: linear-gradient(135deg, #0f1419 0%, #121826 100%);
  --bg-card: rgba(30, 35, 50, 0.75);
  --bg-card-hover: rgba(35, 42, 58, 0.9);
  --bg-header: rgba(22, 28, 42, 0.82);
  --bg-sidebar: rgba(16, 20, 30, 0.92);
  --bg-sidebar-hover: rgba(64, 158, 255, 0.2);
  --bg-dialog: rgba(28, 33, 48, 0.94);
  --bg-input: rgba(20, 25, 38, 0.7);

  --text-primary: #e4e7ed;
  --text-regular: #c0c4cc;
  --text-secondary: #909399;
  --text-sidebar: #a0aec0;
  --text-sidebar-active: #66b1ff;

  --border-color: rgba(255, 255, 255, 0.06);
  --border-light: rgba(255, 255, 255, 0.04);
  --divider-color: rgba(255, 255, 255, 0.06);

  --glass-bg: rgba(28, 33, 48, 0.58);
  --glass-bg-strong: rgba(28, 33, 48, 0.78);
  --glass-border: rgba(255, 255, 255, 0.08);
  --glass-shadow: 0 8px 32px rgba(0, 0, 0, 0.28);
  --glass-shadow-hover: 0 12px 40px rgba(0, 0, 0, 0.42);

  --accent-color: #409EFF;
  --accent-light: #66b1ff;
  --accent-bg: rgba(64, 158, 255, 0.12);

  --login-gradient: linear-gradient(135deg, #1a1a3e 0%, #16213e 50%, #0f3460 100%);
  --stat-num-color: #66b1ff;

  --table-stripe: rgba(64, 158, 255, 0.04);
  --table-hover: rgba(64, 158, 255, 0.08);
}

/* ===== 全局 Reset ===== */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}
html, body, #app {
  height: 100%;
  font-family: 'Helvetica Neue', Helvetica, 'PingFang SC', 'Microsoft YaHei', sans-serif;
  background: var(--bg-primary);
  color: var(--text-primary);
  transition: background 0.3s ease, color 0.3s ease;
}

/* ===== 全局毛玻璃卡片覆盖 Element UI ===== */
.el-card {
  background: var(--glass-bg) !important;
  backdrop-filter: blur(16px) saturate(140%);
  -webkit-backdrop-filter: blur(16px) saturate(140%);
  border: 1px solid var(--glass-border) !important;
  border-radius: 14px !important;
  box-shadow: var(--glass-shadow) !important;
  transition: all 0.3s ease !important;
}
.el-card:hover {
  box-shadow: var(--glass-shadow-hover) !important;
  transform: translateY(-1px);
}
.el-card__header {
  border-bottom: 1px solid var(--border-color) !important;
  background: transparent !important;
  color: var(--text-primary) !important;
  font-weight: 600;
  border-radius: 14px 14px 0 0 !important;
}
.el-card__body {
  color: var(--text-regular) !important;
}

/* ===== 毛玻璃对话框 ===== */
.el-dialog {
  background: var(--bg-dialog) !important;
  backdrop-filter: blur(20px) saturate(140%);
  -webkit-backdrop-filter: blur(20px) saturate(140%);
  border: 1px solid var(--glass-border) !important;
  border-radius: 16px !important;
  box-shadow: var(--glass-shadow-hover) !important;
}
.el-dialog__header {
  border-bottom: 1px solid var(--border-color) !important;
}
.el-dialog__title {
  color: var(--text-primary) !important;
  font-weight: 600;
}
.el-dialog__body {
  color: var(--text-regular) !important;
}

/* ===== 毛玻璃输入框 ===== */
.el-input__inner {
  background: var(--bg-input) !important;
  backdrop-filter: blur(8px);
  -webkit-backdrop-filter: blur(8px);
  border: 1px solid var(--border-color) !important;
  color: var(--text-primary) !important;
  border-radius: 8px !important;
  transition: all 0.3s ease !important;
}
.el-input__inner:focus {
  border-color: var(--accent-color) !important;
  box-shadow: 0 0 0 2px var(--accent-bg) !important;
}
.el-input__inner::placeholder {
  color: var(--text-secondary) !important;
}
.el-textarea__inner {
  background: var(--bg-input) !important;
  backdrop-filter: blur(8px);
  -webkit-backdrop-filter: blur(8px);
  border: 1px solid var(--border-color) !important;
  color: var(--text-primary) !important;
  border-radius: 8px !important;
}
.el-textarea__inner:focus {
  border-color: var(--accent-color) !important;
}

/* ===== 毛玻璃表格 ===== */
.el-table {
  background: transparent !important;
  color: var(--text-primary) !important;
}
.el-table th.el-table__cell {
  background: var(--glass-bg) !important;
  backdrop-filter: blur(12px);
  -webkit-backdrop-filter: blur(12px);
  border-bottom: 1px solid var(--border-color) !important;
  color: var(--text-primary) !important;
  font-weight: 600;
}
.el-table tr {
  background: transparent !important;
}
.el-table--striped .el-table__body tr.el-table__row--striped td {
  background: var(--table-stripe) !important;
}
.el-table__body tr:hover > td {
  background: var(--table-hover) !important;
}
.el-table td.el-table__cell {
  border-bottom: 1px solid var(--border-light) !important;
  color: var(--text-regular) !important;
}
.el-table__empty-text {
  color: var(--text-secondary) !important;
}

/* ===== 毛玻璃分页 ===== */
.el-pagination .btn-prev,
.el-pagination .btn-next,
.el-pager li {
  background: var(--glass-bg) !important;
  backdrop-filter: blur(8px);
  -webkit-backdrop-filter: blur(8px);
  border: 1px solid var(--glass-border) !important;
  color: var(--text-regular) !important;
  border-radius: 8px !important;
}
.el-pager li.active {
  background: var(--accent-color) !important;
  color: #fff !important;
  border-color: var(--accent-color) !important;
}

/* ===== 毛玻璃下拉菜单 ===== */
.el-dropdown-menu {
  background: var(--bg-card) !important;
  backdrop-filter: blur(18px) saturate(140%);
  -webkit-backdrop-filter: blur(18px) saturate(140%);
  border: 1px solid var(--glass-border) !important;
  border-radius: 12px !important;
  box-shadow: var(--glass-shadow) !important;
}
.el-dropdown-menu__item {
  color: var(--text-regular) !important;
}
.el-dropdown-menu__item:hover {
  background: var(--accent-bg) !important;
  color: var(--accent-color) !important;
}

/* ===== 毛玻璃选择器 ===== */
.el-select-dropdown {
  background: var(--bg-card) !important;
  backdrop-filter: blur(16px) saturate(140%);
  -webkit-backdrop-filter: blur(16px) saturate(140%);
  border: 1px solid var(--glass-border) !important;
}
.el-select-dropdown__item {
  color: var(--text-regular) !important;
}
.el-select-dropdown__item.hover,
.el-select-dropdown__item:hover {
  background: var(--accent-bg) !important;
}
.el-select-dropdown__item.selected {
  color: var(--accent-color) !important;
}

/* ===== 毛玻璃消息提示 ===== */
.el-message {
  background: var(--bg-card) !important;
  backdrop-filter: blur(16px) saturate(140%);
  -webkit-backdrop-filter: blur(16px) saturate(140%);
  border: 1px solid var(--glass-border) !important;
  border-radius: 12px !important;
  box-shadow: var(--glass-shadow) !important;
}

/* ===== 毛玻璃按钮增强 ===== */
.el-button--default {
  background: var(--glass-bg) !important;
  backdrop-filter: blur(8px);
  -webkit-backdrop-filter: blur(8px);
  border: 1px solid var(--glass-border) !important;
  color: var(--text-regular) !important;
  border-radius: 8px !important;
  transition: all 0.3s ease !important;
}
.el-button--default:hover {
  background: var(--bg-card-hover) !important;
  border-color: var(--accent-color) !important;
  color: var(--accent-color) !important;
}

/* ===== 毛玻璃表单标签 ===== */
.el-form-item__label {
  color: var(--text-primary) !important;
}

/* ===== 毛玻璃单选框按钮 ===== */
.el-radio-button__inner {
  background: var(--glass-bg) !important;
  backdrop-filter: blur(8px);
  -webkit-backdrop-filter: blur(8px);
  border-color: var(--border-color) !important;
  color: var(--text-regular) !important;
}
.el-radio-button:first-child .el-radio-button__inner {
  border-radius: 8px 0 0 8px !important;
}
.el-radio-button:last-child .el-radio-button__inner {
  border-radius: 0 8px 8px 0 !important;
}

/* ===== 标签页 ===== */
.el-tabs__header {
  border-bottom-color: var(--border-color) !important;
}
.el-tabs__item {
  color: var(--text-secondary) !important;
}
.el-tabs__item.is-active {
  color: var(--accent-color) !important;
}
.el-tabs__active-bar {
  background-color: var(--accent-color) !important;
}

/* ===== 穿梭框 ===== */
.el-transfer-panel {
  background: var(--glass-bg) !important;
  backdrop-filter: blur(12px);
  -webkit-backdrop-filter: blur(12px);
  border: 1px solid var(--glass-border) !important;
  border-radius: 12px !important;
}
.el-transfer-panel__header {
  background: transparent !important;
  border-bottom: 1px solid var(--border-color) !important;
  color: var(--text-primary) !important;
}
.el-transfer-panel__body {
  color: var(--text-regular) !important;
}

/* ===== 滚动条美化 ===== */
::-webkit-scrollbar {
  width: 6px;
  height: 6px;
}
::-webkit-scrollbar-track {
  background: transparent;
}
::-webkit-scrollbar-thumb {
  background: rgba(128, 128, 128, 0.3);
  border-radius: 3px;
}
::-webkit-scrollbar-thumb:hover {
  background: rgba(128, 128, 128, 0.5);
}

/* ===== 全局过渡 ===== */
body {
  transition: background 0.3s ease, color 0.3s ease;
}
</style>
