package com.moneyfarm.sections.transferin.sipp.fragments;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderIconMarkdown;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SippTransferInConfirmFragment.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInConfirmFragment;", "Lcom/moneyfarm/sections/transferin/sipp/fragments/AbsSippTransferInStepFragment;", "<init>", "()V", "header", "Lcom/moneyfarm/ui/HeaderIconMarkdown;", "getHeader", "()Lcom/moneyfarm/ui/HeaderIconMarkdown;", "header$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class SippTransferInConfirmFragment extends AbsSippTransferInStepFragment {

    /* renamed from: header$delegate, reason: from kotlin metadata */
    private final Lazy header = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInConfirmFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            HeaderIconMarkdown header_delegate$lambda$0;
            header_delegate$lambda$0 = SippTransferInConfirmFragment.header_delegate$lambda$0(SippTransferInConfirmFragment.this);
            return header_delegate$lambda$0;
        }
    });

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: SippTransferInConfirmFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInConfirmFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/transferin/sipp/fragments/SippTransferInConfirmFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SippTransferInConfirmFragment newInstance() {
            return new SippTransferInConfirmFragment();
        }
    }

    private final HeaderIconMarkdown getHeader() {
        return (HeaderIconMarkdown) this.header.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HeaderIconMarkdown header_delegate$lambda$0(SippTransferInConfirmFragment sippTransferInConfirmFragment) {
        Context requireContext = sippTransferInConfirmFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        return new HeaderIconMarkdown(requireContext);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        getHeader().setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        HeaderIconMarkdown header = getHeader();
        header.setIcon(R.drawable.ic_tick_info_rounded_revert, 1);
        header.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17532getTransferSippSessionSuccessTitleJxLJQgU(), new MfSParam[0]), 1);
        HeaderBaseMarkdown.setMarkdown$default(header, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17531getTransferSippSessionSuccessMarkdownJxLJQgU(), new MfSParam[0]), 1, null, 4, null);
        ButtonSimple btnContinue = getParent().getBtnContinue(getParent().getView());
        if (btnContinue != null) {
            ButtonSimple.setText$default(btnContinue, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17530getTransferSippSessionSuccessCtaCompleteJxLJQgU(), new MfSParam[0]), false, 2, null);
        }
        ButtonSimple btnContinue2 = getParent().getBtnContinue(getParent().getView());
        if (btnContinue2 != null) {
            btnContinue2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.transferin.sipp.fragments.SippTransferInConfirmFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SippTransferInConfirmFragment.onCreateView$lambda$2$lambda$1(SippTransferInConfirmFragment.this, view);
                }
            });
        }
        return header;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$2$lambda$1(SippTransferInConfirmFragment sippTransferInConfirmFragment, View view) {
        sippTransferInConfirmFragment.getParent().goNext();
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.PortfolioSIPPTransferConfirmation;
    }
}
