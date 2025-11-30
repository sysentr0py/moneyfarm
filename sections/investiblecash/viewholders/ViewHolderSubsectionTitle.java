package com.moneyfarm.sections.investiblecash.viewholders;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryInvestibleCashSubsectionTitleBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.sections.investiblecash.models.SubsectionTitleUiModel;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderSubsectionTitle.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/viewholders/ViewHolderSubsectionTitle;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryInvestibleCashSubsectionTitleBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryInvestibleCashSubsectionTitleBinding;)V", "bind", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/investiblecash/models/SubsectionTitleUiModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderSubsectionTitle extends RecyclerView.ViewHolder {
    private final EntryInvestibleCashSubsectionTitleBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ViewHolderSubsectionTitle(EntryInvestibleCashSubsectionTitleBinding entryInvestibleCashSubsectionTitleBinding, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryInvestibleCashSubsectionTitleBinding);
    }

    private ViewHolderSubsectionTitle(EntryInvestibleCashSubsectionTitleBinding entryInvestibleCashSubsectionTitleBinding) {
        super(entryInvestibleCashSubsectionTitleBinding.getRoot());
        this.binding = entryInvestibleCashSubsectionTitleBinding;
    }

    /* compiled from: ViewHolderSubsectionTitle.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/viewholders/ViewHolderSubsectionTitle$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/investiblecash/viewholders/ViewHolderSubsectionTitle;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderSubsectionTitle get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryInvestibleCashSubsectionTitleBinding inflate = EntryInvestibleCashSubsectionTitleBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderSubsectionTitle(inflate, null);
        }
    }

    public final void bind(SubsectionTitleUiModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        EntryInvestibleCashSubsectionTitleBinding entryInvestibleCashSubsectionTitleBinding = this.binding;
        TextView subsectionTitleTitle = entryInvestibleCashSubsectionTitleBinding.subsectionTitleTitle;
        Intrinsics.checkNotNullExpressionValue(subsectionTitleTitle, "subsectionTitleTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(subsectionTitleTitle, model.getTitle());
        TextView subsectionTitleSubtitle = entryInvestibleCashSubsectionTitleBinding.subsectionTitleSubtitle;
        Intrinsics.checkNotNullExpressionValue(subsectionTitleSubtitle, "subsectionTitleSubtitle");
        DSExtensionsKt.setTextAndHideIfEmpty(subsectionTitleSubtitle, model.getSubtitle());
    }
}
