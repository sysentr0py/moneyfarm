package com.moneyfarm.sections.portfolio.assetTransfer;

import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.net.MailTo;
import androidx.lifecycle.ViewModel;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferAction;
import com.moneyfarm.sections.portfolio.assetTransfer.AssetTransferEvent;
import com.salesforce.marketingcloud.UrlHandler;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: AssetTransferViewModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/portfolio/assetTransfer/AssetTransferViewModel;", "Landroidx/lifecycle/ViewModel;", "userId", "", "userSign", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/portfolio/assetTransfer/AssetTransferEvent;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "onAction", "", UrlHandler.ACTION, "Lcom/moneyfarm/sections/portfolio/assetTransfer/AssetTransferAction;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AssetTransferViewModel extends ViewModel {

    @Deprecated
    public static final String INFO_EMAIL = "info@moneyfarm.com";
    private final MutableStateFlow<AssetTransferEvent> _state;
    private final String userId;
    private final String userSign;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public AssetTransferViewModel(String userId, String userSign) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(userSign, "userSign");
        this.userId = userId;
        this.userSign = userSign;
        this._state = StateFlowKt.MutableStateFlow(AssetTransferEvent.Idle.INSTANCE);
    }

    /* compiled from: AssetTransferViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/portfolio/assetTransfer/AssetTransferViewModel$Companion;", "", "<init>", "()V", "INFO_EMAIL", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final StateFlow<AssetTransferEvent> getState() {
        return this._state;
    }

    public final void onAction(AssetTransferAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AssetTransferAction.CompleteForm) {
            MutableStateFlow<AssetTransferEvent> mutableStateFlow = this._state;
            do {
            } while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), new AssetTransferEvent.SendEmail(Uri.parse(((AssetTransferAction.CompleteForm) action).getUri()))));
            return;
        }
        if (!(action instanceof AssetTransferAction.SendRequest)) {
            if (!Intrinsics.areEqual(action, AssetTransferAction.None.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            MutableStateFlow<AssetTransferEvent> mutableStateFlow2 = this._state;
            do {
            } while (!mutableStateFlow2.compareAndSet(mutableStateFlow2.getValue(), AssetTransferEvent.Idle.INSTANCE));
            return;
        }
        MutableStateFlow<AssetTransferEvent> mutableStateFlow3 = this._state;
        do {
        } while (!mutableStateFlow3.compareAndSet(mutableStateFlow3.getValue(), new AssetTransferEvent.SendEmail(Uri.parse(MailTo.MAILTO_SCHEME + Uri.encode(INFO_EMAIL) + "?subject=" + Uri.encode(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14965getPortfolioAssetTransferMailTitleJxLJQgU(), new MfSParam(MfSParam.Key.UserId.INSTANCE, this.userId))) + "&body=" + Uri.encode(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14964getPortfolioAssetTransferMailBodyJxLJQgU(), new MfSParam(MfSParam.Key.Name.INSTANCE, this.userSign)))))));
    }
}
