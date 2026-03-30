package com.yu.hu.bletools.feature.scan

/**
 * huyu create
 * 2026/3/30 11:58
 */
data class ScanUiState(
    val isScanning: Boolean,
    val config: ScanConfig = ScanConfig(),
    val devices: List<String>
)

/**
 * 扫描配置
 */
data class ScanConfig(
    val nameOrAddress: String? = null
)

