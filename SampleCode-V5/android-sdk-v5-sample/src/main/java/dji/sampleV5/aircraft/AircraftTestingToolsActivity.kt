package dji.sampleV5.aircraft

import android.os.Bundle
import androidx.fragment.app.commit
import dji.sampleV5.aircraft.data.AircraftFragmentPageInfoFactory
import dji.sampleV5.aircraft.data.CommonFragmentPageInfoFactory
import dji.sampleV5.aircraft.data.FragmentPageItemList

// 正確的 Import 寫法
import dji.sampleV5.aircraft.pages.WaypointV3Fragment
import dji.sampleV5.aircraft.pages.VirtualStickFragment

class AircraftTestingToolsActivity : TestingToolsActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. 讀取從首頁傳過來的標籤
        val showWaypoint = intent.getBooleanExtra("SHOW_WAYPOINT", false)
        val showHover = intent.getBooleanExtra("SHOW_VIRTUAL_STICK", false)

        // 2. 判斷是否需要自動開啟右側介面
        // 💡 提醒：如果底下的 R.id.fragment_container 呈現紅色，
        // 請將它改為你 XML 中的實際容器 ID (例如 R.id.main_fragment_container)
        if (showWaypoint) {
            supportFragmentManager.commit {
                replace(R.id.fragment_container, WaypointV3Fragment())
            }
        } else if (showHover) {
            supportFragmentManager.commit {
                replace(R.id.fragment_container, VirtualStickFragment())
            }
        }
    }

    override fun loadPages() {
        msdkCommonOperateVm.apply {
            val itemList = LinkedHashSet<FragmentPageItemList>().also {
                it.add(CommonFragmentPageInfoFactory().createPageInfo())
                it.add(AircraftFragmentPageInfoFactory().createPageInfo())
            }
            loaderItem(itemList)
        }
    }

    override fun loadTitleView() {
        supportFragmentManager.commit {
            replace(R.id.main_info_fragment_container, AircraftMSDKInfoFragment())
        }
    }
}