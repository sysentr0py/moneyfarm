package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.snackbar.Snackbar;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.FeatureList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsDesignSystemFeatureListFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemFeatureListFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemFeatureListFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemFeatureList;

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        addTitle(parent, "Feature list");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FeatureList featureList = new FeatureList(context, null, 0, 6, null);
        featureList.setItems(CollectionsKt.listOf((Object[]) new FeatureList.Item[]{new FeatureList.Item("Pump and dump", DSExtensionsKt.LOREM_IPSUM_LONG, null, HugeIcons.INSTANCE.getIcon("bitcoin-circle"), null, 20, null), new FeatureList.Item("It's going to zero", "uiahdaihdiusahduishdiusahdiuhdiu", null, HugeIcons.INSTANCE.getIcon("waterfall-down-01"), null, 20, null), new FeatureList.Item("jsua9idhasiudhi", "asdiuashduisadh", null, HugeIcons.INSTANCE.getIcon("books-01"), null, 20, null), new FeatureList.Item("IconRes and link", DSExtensionsKt.LOREM_IPSUM_LONG, new FeatureList.Item.LinkModel("Learn more", new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsDesignSystemFeatureListFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DevOptsDesignSystemFeatureListFragment.setup$lambda$2$lambda$1$lambda$0(view);
            }
        }), HugeIcons.INSTANCE.getIcon("user-account"), null, 16, null)}));
        Unit unit = Unit.INSTANCE;
        addContent(parent, featureList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setup$lambda$2$lambda$1$lambda$0(View view) {
        Snackbar.make(view, "Learn more clicked", -1).show();
    }
}
