package com.moneyfarm.sections.investiblecash.viewholders;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryInvestibleCashHeaderBinding;
import com.moneyfarm.sections.investiblecash.models.HeaderUiModel;
import com.moneyfarm.ui.BlurTextView;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.models.UiModelCta;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderHeader.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/viewholders/ViewHolderHeader;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryInvestibleCashHeaderBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryInvestibleCashHeaderBinding;)V", "bind", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/investiblecash/models/HeaderUiModel;", "onAction", "Lkotlin/Function1;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderHeader extends RecyclerView.ViewHolder {
    private final EntryInvestibleCashHeaderBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ViewHolderHeader(EntryInvestibleCashHeaderBinding entryInvestibleCashHeaderBinding, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryInvestibleCashHeaderBinding);
    }

    private ViewHolderHeader(EntryInvestibleCashHeaderBinding entryInvestibleCashHeaderBinding) {
        super(entryInvestibleCashHeaderBinding.getRoot());
        this.binding = entryInvestibleCashHeaderBinding;
    }

    /* compiled from: ViewHolderHeader.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/investiblecash/viewholders/ViewHolderHeader$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/investiblecash/viewholders/ViewHolderHeader;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderHeader get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryInvestibleCashHeaderBinding inflate = EntryInvestibleCashHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderHeader(inflate, null);
        }
    }

    public final void bind(final HeaderUiModel model, final Function1<? super UiModelCta.Action, Unit> onAction) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        EntryInvestibleCashHeaderBinding entryInvestibleCashHeaderBinding = this.binding;
        entryInvestibleCashHeaderBinding.headerInvestibleCashLabel.setText(model.getInvestibleCashLabel());
        BlurTextView blurTextView = entryInvestibleCashHeaderBinding.headerInvestibleCashValue;
        blurTextView.setBlurSupport(true);
        blurTextView.setText(model.getInvestibleCashValue(), Boolean.valueOf(model.getPrivateMode()));
        entryInvestibleCashHeaderBinding.headerAvailableCashLabel.setText(model.getAvailableCashLabel());
        BlurTextView blurTextView2 = entryInvestibleCashHeaderBinding.headerAvailableCashValue;
        blurTextView2.setBlurSupport(true);
        blurTextView2.setText(model.getAvailableCashValue(), Boolean.valueOf(model.getPrivateMode()));
        entryInvestibleCashHeaderBinding.headerShareInvestingCashLabel.setText(model.getShareInvestingCashLabel());
        BlurTextView blurTextView3 = entryInvestibleCashHeaderBinding.headerShareInvestingCashValue;
        blurTextView3.setBlurSupport(true);
        blurTextView3.setText(model.getShareInvestingCashValue(), Boolean.valueOf(model.getPrivateMode()));
        ButtonSimple buttonSimple = entryInvestibleCashHeaderBinding.headerAddFundsCta;
        buttonSimple.setStyle(model.getAddFundsCta().getStyle());
        ButtonSimple.setText$default(buttonSimple, model.getAddFundsCta().getLabel(), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.investiblecash.viewholders.ViewHolderHeader$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewHolderHeader.bind$lambda$5$lambda$4$lambda$3(Function1.this, model, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$5$lambda$4$lambda$3(Function1 function1, HeaderUiModel headerUiModel, View view) {
        function1.invoke(headerUiModel.getAddFundsCta().getAction());
    }
}
