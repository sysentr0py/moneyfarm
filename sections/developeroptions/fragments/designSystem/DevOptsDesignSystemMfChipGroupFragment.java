package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.MfChipGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemMfChipGroupFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemMfChipGroupFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemMfChipGroupFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemMfChipGroup;

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        List<MfChipGroup.Item> listOf = CollectionsKt.listOf((Object[]) new MfChipGroup.Item[]{new MfChipGroup.Item(0, "hsaduiad", null, false, 12, null), new MfChipGroup.Item(1, "asiodhaiod", HugeIcons.INSTANCE.getIcon("customer-support"), false, 8, null), new MfChipGroup.Item(2, "uewuirew", null, false, 12, null), new MfChipGroup.Item(3, "euihfdufa", null, false, 12, null), new MfChipGroup.Item(4, "vncjkvncxsv", null, false, 12, null)});
        addTitle(parent, "Single selection");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MfChipGroup mfChipGroup = new MfChipGroup(context, null, 0, 6, null);
        mfChipGroup.setItems(listOf, false);
        Unit unit = Unit.INSTANCE;
        addContent(parent, mfChipGroup);
        addTitle(parent, "Multi selection");
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        MfChipGroup mfChipGroup2 = new MfChipGroup(context2, null, 0, 6, null);
        mfChipGroup2.setItems(listOf, true);
        Unit unit2 = Unit.INSTANCE;
        addContent(parent, mfChipGroup2);
    }
}
