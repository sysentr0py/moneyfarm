package com.moneyfarm.sections.activities.trade;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.UiComponentTradeDetailsInfoCtaBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.LinkStyle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.activities.trade.models.TradeDetailsSection;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InfoCtaViewHolder.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/activities/trade/InfoCtaViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/UiComponentTradeDetailsInfoCtaBinding;", "<init>", "(Lcom/moneyfarm/databinding/UiComponentTradeDetailsInfoCtaBinding;)V", "bind", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/activities/trade/models/TradeDetailsSection$InfoCta;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InfoCtaViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final UiComponentTradeDetailsInfoCtaBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoCtaViewHolder(UiComponentTradeDetailsInfoCtaBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        binding.getRoot().setStyle(LinkStyle.Small);
    }

    public final void bind(final TradeDetailsSection.InfoCta model) {
        Intrinsics.checkNotNullParameter(model, "model");
        final LinkSimple root = this.binding.getRoot();
        root.setText(MfS.INSTANCE.m12700smithersCeaDx_A(model.m18180getLabelJxLJQgU(), new MfSParam[0]));
        root.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.activities.trade.InfoCtaViewHolder$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InfoCtaViewHolder.bind$lambda$4$lambda$3(LinkSimple.this, model, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$4$lambda$3(LinkSimple linkSimple, TradeDetailsSection.InfoCta infoCta, View view) {
        Context context = linkSimple.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity != null) {
            final BottomSheetDialog bottomSheetDialog = new BottomSheetDialog();
            BottomSheetContent bottomSheetContent = new BottomSheetContent(parentFragmentActivity);
            bottomSheetContent.setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(infoCta.m18182getSheetTitleJxLJQgU(), new MfSParam[0]));
            bottomSheetContent.setText(MfS.INSTANCE.m12700smithersCeaDx_A(infoCta.m18181getSheetContentJxLJQgU(), new MfSParam[0]));
            BottomSheetContent.setButton$default(bottomSheetContent, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.activities.trade.InfoCtaViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BottomSheetDialog.this.dismiss();
                }
            }, 4, null);
            FragmentManager supportFragmentManager = parentFragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            BottomSheetDialog.setCustomView$default(bottomSheetDialog.showEmpty(supportFragmentManager), bottomSheetContent, null, 2, null);
        }
    }
}
