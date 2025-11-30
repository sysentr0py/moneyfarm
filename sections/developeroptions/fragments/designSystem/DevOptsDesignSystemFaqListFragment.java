package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.FaqList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemFaqListFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemFaqListFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemFaqListFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemFaqList;

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "FAQ");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FaqList faqList = new FaqList(context, null, 0, 6, null);
        faqList.setItems("Got it", CollectionsKt.listOf((Object[]) new FaqList.Item[]{new FaqList.Item.Faq("What u asking ?", DSExtensionsKt.LOREM_IPSUM_LONG, null, 4, null), new FaqList.Item.Faq("iuhweisudfhwiudhsiad", DSExtensionsKt.LOREM_IPSUM_LONG, null, 4, null), new FaqList.Item.ReadMore("IDK read more", "https://www.moneyfarm.com/it/aiuto/#domandeFrequenti", null, 4, null)}));
        Unit unit = Unit.INSTANCE;
        addContent(parent, faqList);
    }
}
