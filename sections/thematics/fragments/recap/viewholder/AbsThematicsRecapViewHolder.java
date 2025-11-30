package com.moneyfarm.sections.thematics.fragments.recap.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryThematicsRecapHolderBinding;
import com.moneyfarm.sections.thematics.fragments.recap.models.AbsThematicsRecapViewHolderModel;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.common.AbsViewHolderSkeleton;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsThematicsRecapViewHolder.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b'\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0004J\u0012\u0010\u0013\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/viewholder/AbsThematicsRecapViewHolder;", "Lcom/moneyfarm/ui/common/AbsViewHolderSkeleton;", "childView", "Landroid/view/View;", "parent", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/EntryThematicsRecapHolderBinding;", "skeletonLayoutRes", "", "<init>", "(Landroid/view/View;Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/EntryThematicsRecapHolderBinding;Ljava/lang/Integer;)V", "handleState", "", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "setItem", "portfolioViewHolderModel", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/AbsThematicsRecapViewHolderModel;", "setupHeader", "header", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class AbsThematicsRecapViewHolder extends AbsViewHolderSkeleton {
    public static final int $stable = 8;
    private final EntryThematicsRecapHolderBinding binding;
    private final ViewGroup parent;

    /* compiled from: AbsThematicsRecapViewHolder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ViewHolderState.values().length];
            try {
                iArr[ViewHolderState.NOT_READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ViewHolderState.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ViewHolderState.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ViewHolderState.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ AbsThematicsRecapViewHolder(View view, ViewGroup viewGroup, EntryThematicsRecapHolderBinding entryThematicsRecapHolderBinding, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, viewGroup, entryThematicsRecapHolderBinding, (i & 8) != 0 ? null : num);
        if ((i & 4) != 0) {
            entryThematicsRecapHolderBinding = EntryThematicsRecapHolderBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(entryThematicsRecapHolderBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbsThematicsRecapViewHolder(View childView, ViewGroup parent, EntryThematicsRecapHolderBinding binding, Integer num) {
        super(parent, r0, num);
        Intrinsics.checkNotNullParameter(childView, "childView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(binding, "binding");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.parent = parent;
        this.binding = binding;
        binding.thematicsRecapHolderWrapper.addView(childView);
        binding.thematicsRecapHolderTitle.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16));
    }

    private final void handleState(ViewHolderState state) {
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            this.itemView.setVisibility(8);
            this.itemView.setLayoutParams(new RecyclerView.LayoutParams(0, 0));
        } else {
            if (i != 2 && i != 3 && i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (state == ViewHolderState.LOADING) {
                showSkeleton();
            } else {
                hideSkeleton();
            }
            this.itemView.setVisibility(0);
            this.itemView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void setItem(AbsThematicsRecapViewHolderModel portfolioViewHolderModel) {
        Intrinsics.checkNotNullParameter(portfolioViewHolderModel, "portfolioViewHolderModel");
        handleState(portfolioViewHolderModel.getState());
        setupHeader(portfolioViewHolderModel.getHeader());
    }

    private final void setupHeader(String header) {
        String str = header;
        HeaderSimple.setSubtitle$default(this.binding.thematicsRecapHolderTitle, str, 0, 2, null);
        HeaderSimple thematicsRecapHolderTitle = this.binding.thematicsRecapHolderTitle;
        Intrinsics.checkNotNullExpressionValue(thematicsRecapHolderTitle, "thematicsRecapHolderTitle");
        thematicsRecapHolderTitle.setVisibility(header != null && str.length() > 0 ? 0 : 8);
    }
}
