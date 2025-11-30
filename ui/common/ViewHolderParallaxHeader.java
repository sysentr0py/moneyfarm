package com.moneyfarm.ui.common;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderParallaxHeader.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u0011\u001a\u00020\u00122\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\tR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ui/common/ViewHolderParallaxHeader;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "v", "Landroid/view/View;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "parallaxHeight", "", "getParallaxBG", "Lkotlin/Function0;", "<init>", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;ILkotlin/jvm/functions/Function0;)V", "mParallaxEnabled", "", "mAttached", "mPadding", "mParallaxHeight", "updateParallax", "", "enableParallax", "enable", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public class ViewHolderParallaxHeader extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private boolean mAttached;
    private final int mPadding;
    private boolean mParallaxEnabled;
    private final int mParallaxHeight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderParallaxHeader(View v, final RecyclerView recyclerView, int i, final Function0<? extends View> getParallaxBG) {
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(getParallaxBG, "getParallaxBG");
        this.mParallaxEnabled = true;
        int dimensionPixelSize = v.getContext().getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
        this.mPadding = dimensionPixelSize;
        this.mParallaxHeight = dimensionPixelSize + i;
        if (recyclerView != null) {
            recyclerView.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: com.moneyfarm.ui.common.ViewHolderParallaxHeader.1
                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public void onChildViewAttachedToWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (Intrinsics.areEqual(ViewHolderParallaxHeader.this.itemView, view)) {
                        ViewHolderParallaxHeader.this.mAttached = true;
                        ViewHolderParallaxHeader.this.updateParallax(recyclerView, getParallaxBG);
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public void onChildViewDetachedFromWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (Intrinsics.areEqual(ViewHolderParallaxHeader.this.itemView, view)) {
                        ViewHolderParallaxHeader.this.mAttached = false;
                        ViewHolderParallaxHeader.this.updateParallax(recyclerView, getParallaxBG);
                    }
                }
            });
        }
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.moneyfarm.ui.common.ViewHolderParallaxHeader.2
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onScrolled(recyclerView2, dx, dy);
                    ViewHolderParallaxHeader.this.updateParallax(recyclerView2, getParallaxBG);
                }
            });
        }
    }

    public final void updateParallax(RecyclerView recyclerView, Function0<? extends View> getParallaxBG) {
        View invoke;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(getParallaxBG, "getParallaxBG");
        if (recyclerView == null || (invoke = getParallaxBG.invoke()) == null || (layoutParams = invoke.getLayoutParams()) == null) {
            return;
        }
        int bottom = this.itemView.getBottom() - this.mPadding;
        int i = 0;
        if (this.mAttached) {
            i = !this.mParallaxEnabled ? this.itemView.getBottom() : Math.max(0, bottom + Math.min(this.mParallaxHeight, (int) ((bottom / this.itemView.getHeight()) * this.mParallaxHeight)));
        }
        layoutParams.height = i;
        invoke.setLayoutParams(layoutParams);
    }

    public final void enableParallax(boolean enable, RecyclerView recyclerView, Function0<? extends View> getParallaxBG) {
        Intrinsics.checkNotNullParameter(getParallaxBG, "getParallaxBG");
        this.mParallaxEnabled = enable;
        updateParallax(recyclerView, getParallaxBG);
    }
}
