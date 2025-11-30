package com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.domain.repository.ForeignTaxFormRepository;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailState;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.formDetail.FormDetailStateIntent;
import java.io.File;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: FormDetailViewModel.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J(\u0010\u001b\u001a\u00020\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010 H\u0002J\u0010\u0010!\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "foreignTaxFormRepository", "Lcom/moneyfarm/domain/repository/ForeignTaxFormRepository;", "<init>", "(Lcom/moneyfarm/domain/repository/ForeignTaxFormRepository;)V", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "_event", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailNavigationEvent;", "event", "Lkotlinx/coroutines/flow/Flow;", "getEvent", "()Lkotlinx/coroutines/flow/Flow;", "onIntent", "", "intent", "Lcom/moneyfarm/sections/instrument/trading/foreignTaxForm/formDetail/FormDetailStateIntent;", "downloadForm", "uuid", "", "updateFormState", "isAccepted", "", "documentIsRequest", "documentPdf", "Ljava/io/File;", "submitForm", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FormDetailViewModel extends ViewModel {
    public static final int $stable = 8;
    private final Channel<FormDetailNavigationEvent> _event;
    private final MutableStateFlow<FormDetailState> _state;
    private final Flow<FormDetailNavigationEvent> event;
    private final ForeignTaxFormRepository foreignTaxFormRepository;

    public FormDetailViewModel(ForeignTaxFormRepository foreignTaxFormRepository) {
        Intrinsics.checkNotNullParameter(foreignTaxFormRepository, "foreignTaxFormRepository");
        this.foreignTaxFormRepository = foreignTaxFormRepository;
        this._state = StateFlowKt.MutableStateFlow(new FormDetailState.FormState(false, false, null, 6, null));
        Channel<FormDetailNavigationEvent> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._event = Channel$default;
        this.event = FlowKt.receiveAsFlow(Channel$default);
    }

    public final StateFlow<FormDetailState> getState() {
        return this._state;
    }

    public final Flow<FormDetailNavigationEvent> getEvent() {
        return this.event;
    }

    public final void onIntent(FormDetailStateIntent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent instanceof FormDetailStateIntent.OnUserAcceptForm) {
            updateFormState$default(this, ((FormDetailStateIntent.OnUserAcceptForm) intent).isAccepted(), false, null, 6, null);
        } else if (intent instanceof FormDetailStateIntent.SubmitForm) {
            submitForm(((FormDetailStateIntent.SubmitForm) intent).getUuid());
        } else {
            if (!(intent instanceof FormDetailStateIntent.OnDownload)) {
                throw new NoWhenBranchMatchedException();
            }
            downloadForm(((FormDetailStateIntent.OnDownload) intent).getUuid());
        }
    }

    private final void downloadForm(String uuid) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FormDetailViewModel$downloadForm$1(this, uuid, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void updateFormState$default(FormDetailViewModel formDetailViewModel, boolean z, boolean z2, File file, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            file = null;
        }
        formDetailViewModel.updateFormState(z, z2, file);
    }

    private final void updateFormState(boolean isAccepted, boolean documentIsRequest, File documentPdf) {
        FormDetailState value;
        FormDetailState.FormState formState;
        MutableStateFlow<FormDetailState> mutableStateFlow = this._state;
        do {
            value = mutableStateFlow.getValue();
            FormDetailState formDetailState = value;
            if (formDetailState instanceof FormDetailState.FormState) {
                formState = ((FormDetailState.FormState) formDetailState).copy(isAccepted, documentIsRequest, documentPdf);
            } else {
                formState = new FormDetailState.FormState(isAccepted, documentIsRequest, documentPdf);
            }
        } while (!mutableStateFlow.compareAndSet(value, formState));
    }

    private final void submitForm(String uuid) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new FormDetailViewModel$submitForm$1(this, uuid, null), 3, null);
    }
}
