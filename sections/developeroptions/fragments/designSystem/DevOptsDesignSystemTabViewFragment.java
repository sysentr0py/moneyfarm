package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.tab.TabItemUi;
import com.moneyfarm.ui.tab.TabItemUiKt;
import com.moneyfarm.ui.tab.TabView;
import com.moneyfarm.ui.tab.TabViewStyle;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemTabViewFragment.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemTabViewFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "Items", "", "Lcom/moneyfarm/ui/tab/TabItemUi;", "getItems", "()Ljava/util/List;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemTabViewFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemTabView;

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    private final List<TabItemUi> getItems() {
        return CollectionsKt.listOf((Object[]) new TabItemUi[]{TabItemUiKt.TabItemUi("First item"), TabItemUiKt.TabItemUi("Second item"), TabItemUiKt.TabItemUi("Third item")});
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "Secondary segmented control");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TabView tabView = new TabView(context, null, 0, 6, null);
        tabView.setStyle(TabViewStyle.SecondarySegment);
        tabView.setSegmentItems(getItems());
        tabView.setSelectedTabItem(tabView.getSegmentItems().get(0));
        Unit unit = Unit.INSTANCE;
        addContent(parent, tabView);
        addTitle(parent, "Chart segmented control");
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        TabView tabView2 = new TabView(context2, null, 0, 6, null);
        tabView2.setStyle(TabViewStyle.Chart);
        tabView2.setSegmentItems(getItems());
        tabView2.setSelectedTabItem(tabView2.getSegmentItems().get(0));
        Unit unit2 = Unit.INSTANCE;
        addContent(parent, tabView2);
        addTitle(parent, "Chart segmented control - With on click action");
        Context context3 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        final TabView tabView3 = new TabView(context3, null, 0, 6, null);
        tabView3.setStyle(TabViewStyle.Chart);
        tabView3.setSegmentItems(getItems());
        tabView3.setSelectedTabItem(tabView3.getSegmentItems().get(0));
        tabView3.setActionOnClick(new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemTabViewFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit3;
                unit3 = DevOptsDesignSystemTabViewFragment.setup$lambda$4$lambda$3$lambda$2(TabView.this, ((Integer) obj).intValue());
                return unit3;
            }
        });
        Unit unit3 = Unit.INSTANCE;
        addContent(parent, tabView3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$4$lambda$3$lambda$2(TabView tabView, int i) {
        Toast.makeText(tabView.getContext(), "Item " + i + " clicked", 0).show();
        return Unit.INSTANCE;
    }
}
