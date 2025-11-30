package com.moneyfarm.sections.pension.add.signature;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.repository.UserSignatureRepository;
import com.moneyfarm.sections.pension.add.signature.SignatureIntent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: SignatureViewModel.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/pension/add/signature/SignatureViewModel;", "Landroidx/lifecycle/ViewModel;", "userSignatureRepository", "Lcom/moneyfarm/domain/repository/UserSignatureRepository;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/domain/repository/UserSignatureRepository;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "_event", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/pension/add/signature/SignatureEvent;", "event", "Lkotlinx/coroutines/flow/Flow;", "getEvent", "()Lkotlinx/coroutines/flow/Flow;", "onIntent", "", "intent", "Lcom/moneyfarm/sections/pension/add/signature/SignatureIntent;", "saveSignature", "signature", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class SignatureViewModel extends ViewModel {
    public static final int $stable = 8;
    private final Channel<SignatureEvent> _event;
    private final Flow<SignatureEvent> event;
    private final Trackers trackers;
    private final UserSignatureRepository userSignatureRepository;

    public SignatureViewModel(UserSignatureRepository userSignatureRepository, Trackers trackers) {
        Intrinsics.checkNotNullParameter(userSignatureRepository, "userSignatureRepository");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.userSignatureRepository = userSignatureRepository;
        this.trackers = trackers;
        Channel<SignatureEvent> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._event = Channel$default;
        this.event = FlowKt.receiveAsFlow(Channel$default);
    }

    public final Flow<SignatureEvent> getEvent() {
        return this.event;
    }

    public final void onIntent(SignatureIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!(intent instanceof SignatureIntent.SaveSignature)) {
            throw new NoWhenBranchMatchedException();
        }
        saveSignature(((SignatureIntent.SaveSignature) intent).getSignature());
    }

    private final void saveSignature(String signature) {
        this.trackers.trackEvent(new TrackableEvent.PensionFctJourneySelected("signature-pad-save-cta", "save CTA on signature pad"));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SignatureViewModel$saveSignature$1(signature, this, null), 3, null);
    }
}
