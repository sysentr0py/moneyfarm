package com.moneyfarm.sections.portfolio.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryPortfolioDetailCardWrapperBinding;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.ui.HeaderSection;
import com.moneyfarm.ui.common.AbsViewHolderSkeleton;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsPortfolioViewHolder.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0004J\b\u0010\u0017\u001a\u00020\u0011H\u0004J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0004J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "Lcom/moneyfarm/ui/common/AbsViewHolderSkeleton;", "content", "Landroid/view/View;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "getContent", "()Landroid/view/View;", "viewHolderWrapperBinding", "Lcom/moneyfarm/databinding/EntryPortfolioDetailCardWrapperBinding;", "getViewHolderWrapperBinding", "()Lcom/moneyfarm/databinding/EntryPortfolioDetailCardWrapperBinding;", "viewHolderWrapperBinding$delegate", "Lkotlin/Lazy;", "setItem", "", "portfolioViewHolderModel", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "handleState", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "hideDecorator", "onErrorState", "getTitleView", "Landroid/widget/TextView;", "setupFooter", "setupHeader", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsPortfolioViewHolder extends AbsViewHolderSkeleton {
    public static final int $stable = 8;
    private final View content;

    /* renamed from: viewHolderWrapperBinding$delegate, reason: from kotlin metadata */
    private final Lazy viewHolderWrapperBinding;

    /* compiled from: AbsPortfolioViewHolder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ViewHolderState.values().length];
            try {
                iArr[ViewHolderState.NOT_READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ViewHolderState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ViewHolderState.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ViewHolderState.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final View getContent() {
        return this.content;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbsPortfolioViewHolder(View view, ViewGroup parent) {
        super(parent, r0, null, 4, null);
        Intrinsics.checkNotNullParameter(parent, "parent");
        LinearLayout root = EntryPortfolioDetailCardWrapperBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false).getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.content = view;
        this.viewHolderWrapperBinding = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.portfolio.viewholder.AbsPortfolioViewHolder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                EntryPortfolioDetailCardWrapperBinding viewHolderWrapperBinding_delegate$lambda$0;
                viewHolderWrapperBinding_delegate$lambda$0 = AbsPortfolioViewHolder.viewHolderWrapperBinding_delegate$lambda$0(AbsPortfolioViewHolder.this);
                return viewHolderWrapperBinding_delegate$lambda$0;
            }
        });
        if (view != null) {
            getViewHolderWrapperBinding().content.addView(view);
        }
        getViewHolderWrapperBinding().decorationHeader.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin32), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin8));
    }

    private final EntryPortfolioDetailCardWrapperBinding getViewHolderWrapperBinding() {
        return (EntryPortfolioDetailCardWrapperBinding) this.viewHolderWrapperBinding.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EntryPortfolioDetailCardWrapperBinding viewHolderWrapperBinding_delegate$lambda$0(AbsPortfolioViewHolder absPortfolioViewHolder) {
        EntryPortfolioDetailCardWrapperBinding bind = EntryPortfolioDetailCardWrapperBinding.bind(absPortfolioViewHolder.getContentView());
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        return bind;
    }

    public final void setItem(AbsPortfolioViewHolderModel portfolioViewHolderModel) {
        Intrinsics.checkNotNullParameter(portfolioViewHolderModel, "portfolioViewHolderModel");
        handleState(portfolioViewHolderModel.getState());
        setupHeader(portfolioViewHolderModel);
        setupFooter(portfolioViewHolderModel);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void handleState(ViewHolderState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            this.itemView.setVisibility(8);
            this.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0));
        } else if (i == 2 || i == 3) {
            this.itemView.setVisibility(0);
            this.itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            onErrorState();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void hideDecorator() {
        HeaderSection decorationHeader = getViewHolderWrapperBinding().decorationHeader;
        Intrinsics.checkNotNullExpressionValue(decorationHeader, "decorationHeader");
        decorationHeader.setVisibility(8);
        LinkSimple decoratorCta = getViewHolderWrapperBinding().decoratorCta;
        Intrinsics.checkNotNullExpressionValue(decoratorCta, "decoratorCta");
        decoratorCta.setVisibility(8);
    }

    public void onErrorState() {
        this.itemView.setVisibility(0);
        this.itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final TextView getTitleView() {
        return getViewHolderWrapperBinding().decorationHeader.getTitleView();
    }

    private final void setupFooter(AbsPortfolioViewHolderModel portfolioViewHolderModel) {
        LinkSimple linkSimple = getViewHolderWrapperBinding().decoratorCta;
        String footerActionLabel = portfolioViewHolderModel.getFooterActionLabel();
        if (footerActionLabel != null) {
            linkSimple.setVisibility(0);
            linkSimple.setText(footerActionLabel);
            linkSimple.setOnClickListener(portfolioViewHolderModel.getFooterActionCallback());
            return;
        }
        linkSimple.setVisibility(8);
    }

    private final void setupHeader(AbsPortfolioViewHolderModel portfolioViewHolderModel) {
        String headerTitle = portfolioViewHolderModel.getHeaderTitle();
        if (headerTitle != null) {
            getViewHolderWrapperBinding().decorationHeader.setVisibility(0);
            getViewHolderWrapperBinding().decorationHeader.setTitle(headerTitle);
        } else {
            getViewHolderWrapperBinding().decorationHeader.setVisibility(8);
        }
    }
}
