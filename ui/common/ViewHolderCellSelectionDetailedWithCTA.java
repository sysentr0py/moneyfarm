package com.moneyfarm.ui.common;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.core.utils.CustomizationUtils;
import com.moneyfarm.databinding.UiComponentSelectionViewWithCtaBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ui.CellSelectionDetailedWithCTA;
import com.moneyfarm.ui.SelectionDetailedView;
import defpackage.TYPE_HEADER;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderCellSelectionDetailedWithCTA.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailedWithCTA;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "mContent", "Lcom/moneyfarm/ui/SelectionDetailedView;", "getMContent", "()Lcom/moneyfarm/ui/SelectionDetailedView;", "binding", "Lcom/moneyfarm/databinding/UiComponentSelectionViewWithCtaBinding;", "setItem", "", "item", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailedWithCTA;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ViewHolderCellSelectionDetailedWithCTA extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final UiComponentSelectionViewWithCtaBinding binding;
    private final SelectionDetailedView mContent;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ViewHolderCellSelectionDetailedWithCTA(ViewGroup parent) {
        super(new CellSelectionDetailedWithCTA(r3));
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        TYPE_HEADER.setRecyclerViewLayoutParams(itemView);
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.CellSelectionDetailedWithCTA");
        this.mContent = ((CellSelectionDetailedWithCTA) view).getContent();
        UiComponentSelectionViewWithCtaBinding bind = UiComponentSelectionViewWithCtaBinding.bind(this.itemView);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
    }

    public final SelectionDetailedView getMContent() {
        return this.mContent;
    }

    public final void setItem(FormCellSelectionDetailedWithCTA item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.mContent.setBadgeText(item.getBadge());
        SelectionDetailedView.setHeader$default(this.mContent, item.get$header(), null, false, 6, null);
        SelectionDetailedView.setText$default(this.mContent, item.get$text(), null, null, 6, null);
        SelectionDetailedView.setFooter$default(this.mContent, item.getFooter(), null, false, 6, null);
        TextView CTAText = this.binding.CTAText;
        Intrinsics.checkNotNullExpressionValue(CTAText, "CTAText");
        DSExtensionsKt.setTextAndHideIfEmpty(CTAText, item.getCTAText());
        ImageView CTAIcon = this.binding.CTAIcon;
        Intrinsics.checkNotNullExpressionValue(CTAIcon, "CTAIcon");
        isNotAttached.setImageResourceAndHideIfEmpty(CTAIcon, item.getCTAIcon());
        final Function0<Unit> onCTAClick = item.onCTAClick();
        if (onCTAClick != null) {
            this.binding.CTAContainer.setClickable(true);
            this.binding.CTAContainer.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.common.ViewHolderCellSelectionDetailedWithCTA$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function0.this.invoke();
                }
            });
        } else {
            this.binding.CTAContainer.setClickable(false);
        }
        CustomizationUtils.Companion.setEnabled$default(CustomizationUtils.INSTANCE, (View) this.binding.CTAContainer, item.get$enabled(), false, 4, (Object) null);
        TYPE_HEADER.setupSelectionBaseView(this.mContent, item);
    }
}
