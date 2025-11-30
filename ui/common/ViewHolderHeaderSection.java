package com.moneyfarm.ui.common;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.ui.HeaderSection;
import defpackage.TYPE_HEADER;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ViewHolderHeaderSection.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\rJ$\u0010\u000e\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderHeaderSection;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Lcom/moneyfarm/ui/HeaderSection;", "<init>", "(Lcom/moneyfarm/ui/HeaderSection;)V", "setPaddingRes", "", RRWebVideoEvent.JsonKeys.LEFT, "", RRWebVideoEvent.JsonKeys.TOP, "right", "bottom", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setItem", "title", "", "subtitle", "hideIfEmpty", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ViewHolderHeaderSection extends RecyclerView.ViewHolder {
    public static final int $stable = 8;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewHolderHeaderSection(HeaderSection view) {
        super(r2);
        Intrinsics.checkNotNullParameter(view, "view");
        HeaderSection headerSection = view;
        TYPE_HEADER.setRecyclerViewLayoutParams(headerSection);
    }

    public static /* synthetic */ void setPaddingRes$default(ViewHolderHeaderSection viewHolderHeaderSection, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            num3 = null;
        }
        if ((i & 8) != 0) {
            num4 = null;
        }
        viewHolderHeaderSection.setPaddingRes(num, num2, num3, num4);
    }

    public final void setPaddingRes(Integer left, Integer top, Integer right, Integer bottom) {
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.HeaderSection");
        ((HeaderSection) view).setPaddingRes(left, top, right, bottom);
    }

    public static /* synthetic */ void setItem$default(ViewHolderHeaderSection viewHolderHeaderSection, CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        viewHolderHeaderSection.setItem(charSequence, charSequence2, z);
    }

    public final void setItem(CharSequence title, CharSequence subtitle, boolean hideIfEmpty) {
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.HeaderSection");
        HeaderSection headerSection = (HeaderSection) view;
        headerSection.setTitle(title);
        headerSection.setSubtitle(subtitle);
        ViewGroup.LayoutParams layoutParams = headerSection.getLayoutParams();
        layoutParams.height = (hideIfEmpty && (title == null || StringsKt.isBlank(title) || subtitle == null || StringsKt.isBlank(subtitle))) ? 0 : -2;
        headerSection.setLayoutParams(layoutParams);
    }
}
