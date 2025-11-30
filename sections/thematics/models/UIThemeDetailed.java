package com.moneyfarm.sections.thematics.models;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UIThemeDetailed.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/thematics/models/UIThemeDetailed;", "Lcom/moneyfarm/sections/thematics/models/UITheme;", "id", "", "title", "illustration", "", "isESG", "", "onCardClickListener", "Landroid/view/View$OnClickListener;", "onLearnMoreClickListener", "isChecked", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZLandroid/view/View$OnClickListener;Landroid/view/View$OnClickListener;Z)V", "getOnCardClickListener", "()Landroid/view/View$OnClickListener;", "getOnLearnMoreClickListener", "()Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class UIThemeDetailed extends UITheme {
    public static final int $stable = 8;
    private final boolean isChecked;
    private final View.OnClickListener onCardClickListener;
    private final View.OnClickListener onLearnMoreClickListener;

    public final View.OnClickListener getOnCardClickListener() {
        return this.onCardClickListener;
    }

    public final View.OnClickListener getOnLearnMoreClickListener() {
        return this.onLearnMoreClickListener;
    }

    /* renamed from: isChecked, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIThemeDetailed(String id, String title, int i, boolean z, View.OnClickListener onCardClickListener, View.OnClickListener onLearnMoreClickListener, boolean z2) {
        super(id, title, i, z);
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(onCardClickListener, "onCardClickListener");
        Intrinsics.checkNotNullParameter(onLearnMoreClickListener, "onLearnMoreClickListener");
        this.onCardClickListener = onCardClickListener;
        this.onLearnMoreClickListener = onLearnMoreClickListener;
        this.isChecked = z2;
    }
}
