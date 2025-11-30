package com.moneyfarm.sections.developeroptions.fragments.designSystem;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.ui.TagView;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: DevOptsDesignSystemTagFragment.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsDesignSystemTagFragment;", "Lcom/moneyfarm/sections/developeroptions/fragments/designSystem/DevOptsAbsDesignSystemFragment;", "<init>", "()V", "mode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "setup", "", "parent", "Landroid/widget/LinearLayout;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsDesignSystemTagFragment extends DevOptsAbsDesignSystemFragment {
    public static final int $stable = 8;
    private final DeveloperOptionsActivity.Mode mode = DeveloperOptionsActivity.Mode.DesignSystemTag;

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public DeveloperOptionsActivity.Mode getMode() {
        return this.mode;
    }

    @Override // com.moneyfarm.sections.developeroptions.fragments.designSystem.DevOptsAbsDesignSystemFragment
    public void setup(LinearLayout parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        for (Pair pair : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("Info Tag", TagView.Style.Info.INSTANCE), TuplesKt.to("Info Tag + icon", TagView.Style.Info.INSTANCE), TuplesKt.to("Neutral Tag", TagView.Style.Neutral.INSTANCE), TuplesKt.to("Neutral Tag + icon", TagView.Style.Neutral.INSTANCE), TuplesKt.to("Positive Tag", TagView.Style.Positive.INSTANCE), TuplesKt.to("Positive Tag + icon", TagView.Style.Positive.INSTANCE), TuplesKt.to("Esg Tag", TagView.Style.Esg.INSTANCE), TuplesKt.to("Esg Tag + icon", TagView.Style.Esg.INSTANCE)})) {
            addTitle(parent, (String) pair.getFirst());
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TagView tagView = new TagView(context, null, 2, null);
            tagView.setText((CharSequence) pair.getFirst());
            tagView.setStyle((TagView.Style) pair.getSecond());
            tagView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            if (StringsKt.contains$default((CharSequence) pair.getFirst(), (CharSequence) "+ icon", false, 2, (Object) null)) {
                TagView.setIcon$default(tagView, HugeIcons.INSTANCE.getIcon("information-circle"), null, 2, null);
            }
            Unit unit = Unit.INSTANCE;
            addContent(parent, tagView);
        }
    }
}
