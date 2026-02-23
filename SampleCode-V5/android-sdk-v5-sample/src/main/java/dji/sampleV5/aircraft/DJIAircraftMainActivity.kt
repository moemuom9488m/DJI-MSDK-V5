package dji.sampleV5.aircraft

import android.content.Intent
import dji.v5.common.utils.GeoidManager
import dji.v5.ux.core.communication.DefaultGlobalPreferences
import dji.v5.ux.core.communication.GlobalPreferencesManager
import dji.v5.ux.core.util.UxSharedPreferencesUtil
import dji.v5.ux.sample.showcase.defaultlayout.DefaultLayoutActivity
import dji.v5.ux.sample.showcase.widgetlist.WidgetsActivity

/**
 * Class Description
 *
 * @author Hoker
 * @date 2022/2/14
 *
 * Copyright (c) 2022, DJI All Rights Reserved.
 */
class DJIAircraftMainActivity : DJIMainActivity() {

    override fun prepareUxActivity() {
        // 這些初始化必須保留，否則進入飛航畫面會報錯
        UxSharedPreferencesUtil.initialize(this)
        GlobalPreferencesManager.initialize(DefaultGlobalPreferences(this))
        GeoidManager.getInstance().init(this)

        // 1. 保留「飛航畫面佈局」入口
        enableDefaultLayout(DefaultLayoutActivity::class.java)

        // 2. 註釋掉「Widget List」，因為你不需要它
        // enableWidgetList(WidgetsActivity::class.java)

        // 3. 設定你自己新增的按鈕 (假設你在 XML 裡新增了這些 ID)
        setupCustomButtons()
    }

    private fun setupCustomButtons() {
        // 實作 Waypoint 航點功能按鈕
        // 注意：這裡先導向 TestingTools，因為 Waypoint 邏輯較複雜，通常實作在該 Activity 的 Fragment 中
        binding.waypointButton.setOnClickListener {
            val intent = Intent(this, AircraftTestingToolsActivity::class.java)
            // 你可以透過 Intent 帶參數，讓 TestingToolsActivity 自動打開 Waypoint 頁面
            intent.putExtra("SHOW_WAYPOINT", true)
            startActivity(intent)
        }

        // 實作 懸停旋轉 (Virtual Stick) 按鈕
        binding.hoverButton.setOnClickListener {
            val intent = Intent(this, AircraftTestingToolsActivity::class.java)
            intent.putExtra("SHOW_VIRTUAL_STICK", true)
            startActivity(intent)
        }
    }

    override fun prepareTestingToolsActivity() {
        // 保留 Testing Tools 作為萬用入口（或者你也可以隱藏它，完全靠自定義按鈕導航）
        enableTestingTools(AircraftTestingToolsActivity::class.java)
    }
}