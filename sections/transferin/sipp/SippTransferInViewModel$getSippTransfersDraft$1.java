package com.moneyfarm.sections.transferin.sipp;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.payment.TransferEntity;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.EmptyStateData;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SippTransferInViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel$getSippTransfersDraft$1", f = "SippTransferInViewModel.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class SippTransferInViewModel$getSippTransfersDraft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SippTransferInViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SippTransferInViewModel$getSippTransfersDraft$1(SippTransferInViewModel sippTransferInViewModel, Continuation<? super SippTransferInViewModel$getSippTransfersDraft$1> continuation) {
        super(2, continuation);
        this.this$0 = sippTransferInViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SippTransferInViewModel$getSippTransfersDraft$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SippTransferInViewModel$getSippTransfersDraft$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        SippRepository sippRepository;
        Object sippTransfersInCurrentSession;
        MutableLiveData mutableLiveData3;
        boolean z;
        int i;
        String m12700smithersCeaDx_A;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        MutableLiveData mutableLiveData6;
        MutableLiveData mutableLiveData7;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z2 = true;
        int i3 = 0;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            mutableLiveData = this.this$0.mPlaceHolderLiveData;
            mutableLiveData.setValue(null);
            mutableLiveData2 = this.this$0.mSippTransfersLiveData;
            mutableLiveData2.setValue(new LiveDataResult.Loading(false, null, 3, null));
            sippRepository = this.this$0.sippRepository;
            this.label = 1;
            sippTransfersInCurrentSession = sippRepository.getSippTransfersInCurrentSession(this);
            if (sippTransfersInCurrentSession == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            sippTransfersInCurrentSession = obj;
        }
        Either either = (Either) sippTransfersInCurrentSession;
        int i4 = 2;
        if (either instanceof Either.Left) {
            mutableLiveData6 = this.this$0.mSippTransfersLiveData;
            mutableLiveData6.setValue(new LiveDataResult.Loading(false, null, 2, null));
            mutableLiveData7 = this.this$0.mPlaceHolderLiveData;
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13922getGenericPlaceholderApiFailureTitleJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13920getGenericPlaceholderApiFailureMarkdownJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13919getGenericPlaceholderApiFailureCtaJxLJQgU(), new MfSParam[0]);
            final SippTransferInViewModel sippTransferInViewModel = this.this$0;
            mutableLiveData7.setValue(new EmptyStateData.Error(null, m12700smithersCeaDx_A2, m12700smithersCeaDx_A3, m12700smithersCeaDx_A4, new Function0() { // from class: com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel$getSippTransfersDraft$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit invokeSuspend$lambda$0;
                    invokeSuspend$lambda$0 = SippTransferInViewModel$getSippTransfersDraft$1.invokeSuspend$lambda$0(SippTransferInViewModel.this);
                    return invokeSuspend$lambda$0;
                }
            }, 1, null));
        } else {
            if (!(either instanceof Either.Right)) {
                throw new NoWhenBranchMatchedException();
            }
            List list = (List) ((Either.Right) either).getValue();
            if (list.isEmpty()) {
                mutableLiveData4 = this.this$0.mSippTransfersLiveData;
                mutableLiveData4.setValue(new LiveDataResult.Loading(false, null, 2, null));
                mutableLiveData5 = this.this$0.mPlaceHolderLiveData;
                String m12700smithersCeaDx_A5 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17516getTransferSippPlaceholderEmptyTitleJxLJQgU(), new MfSParam[0]);
                String m12700smithersCeaDx_A6 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17515getTransferSippPlaceholderEmptyMarkdownJxLJQgU(), new MfSParam[0]);
                HugeIcons icon = HugeIcons.INSTANCE.getIcon("reverse-withdrawal-01");
                String m12700smithersCeaDx_A7 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17514getTransferSippPlaceholderEmptyCtaJxLJQgU(), new MfSParam[0]);
                EmptyStateData.Cta.Style style = EmptyStateData.Cta.Style.ButtonPrimary;
                final SippTransferInViewModel sippTransferInViewModel2 = this.this$0;
                mutableLiveData5.setValue(new EmptyStateData.Generic(null, m12700smithersCeaDx_A5, m12700smithersCeaDx_A6, icon, new EmptyStateData.Cta(m12700smithersCeaDx_A7, style, new Function0() { // from class: com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel$getSippTransfersDraft$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit invokeSuspend$lambda$1;
                        invokeSuspend$lambda$1 = SippTransferInViewModel$getSippTransfersDraft$1.invokeSuspend$lambda$1(SippTransferInViewModel.this);
                        return invokeSuspend$lambda$1;
                    }
                }), 1, null));
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new SippTransferInViewModel.SippTransferTextUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17545getTransferSippSessionSummaryTitle2JxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17543getTransferSippSessionSummaryMarkdown2JxLJQgU(), new MfSParam[0])));
                List<TransferEntity> list2 = list;
                final SippTransferInViewModel sippTransferInViewModel3 = this.this$0;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                for (final TransferEntity transferEntity : list2) {
                    String id = transferEntity.getId();
                    String providerName = transferEntity.getProviderName();
                    String pensionReference = transferEntity.getPensionReference();
                    StringBuilder sb = new StringBuilder();
                    String line1 = transferEntity.getAddress().getLine1();
                    if (line1 != null) {
                        sippTransferInViewModel3.appendNewLine(sb, line1);
                    }
                    String line2 = transferEntity.getAddress().getLine2();
                    if (line2 != null) {
                        sippTransferInViewModel3.appendNewLine(sb, line2);
                    }
                    String line3 = transferEntity.getAddress().getLine3();
                    if (line3 != null) {
                        sippTransferInViewModel3.appendNewLine(sb, line3);
                    }
                    String sb2 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                    if (Intrinsics.areEqual(transferEntity.getTotalValue(), transferEntity.getTransferredValue())) {
                        m12700smithersCeaDx_A = MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, transferEntity.getTotalValue(), false, null, 6, null);
                        z = z2;
                        i = i3;
                    } else {
                        MfS.Companion companion = MfS.INSTANCE;
                        String m17540getTransferSippSessionSummaryItemTransferValuePartialJxLJQgU = MfSSmithersKey.INSTANCE.m17540getTransferSippSessionSummaryItemTransferValuePartialJxLJQgU();
                        z = z2;
                        MfSParam[] mfSParamArr = new MfSParam[i4];
                        i = i3;
                        mfSParamArr[i] = new MfSParam(MfSParam.Key.Portion.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, transferEntity.getTransferredValue(), false, null, 6, null));
                        mfSParamArr[z ? 1 : 0] = new MfSParam(MfSParam.Key.Total.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, transferEntity.getTotalValue(), false, null, 6, null));
                        m12700smithersCeaDx_A = companion.m12700smithersCeaDx_A(m17540getTransferSippSessionSummaryItemTransferValuePartialJxLJQgU, mfSParamArr);
                    }
                    int i5 = i;
                    arrayList2.add(new SippTransferInViewModel.SippTransferItemUI(id, providerName, sb2, pensionReference, m12700smithersCeaDx_A, new MfViewModel.ButtonCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17537getTransferSippSessionSummaryItemCtaDeleteJxLJQgU(), new MfSParam[i5]), new View.OnClickListener() { // from class: com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel$getSippTransfersDraft$1$$ExternalSyntheticLambda2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            SippTransferInViewModel$getSippTransfersDraft$1.invokeSuspend$lambda$7$lambda$6(SippTransferInViewModel.this, transferEntity, view);
                        }
                    }), transferEntity.getIsCrystallised() ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17541getTransferSippSessionSummaryItemWarningCrystallisedJxLJQgU(), new MfSParam[i5]) : null));
                    z2 = z;
                    i3 = 0;
                    i4 = 2;
                }
                arrayList.addAll(arrayList2);
                String m12700smithersCeaDx_A8 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17534getTransferSippSessionSummaryCtaAdd2JxLJQgU(), new MfSParam[0]);
                final SippTransferInViewModel sippTransferInViewModel4 = this.this$0;
                arrayList.add(new SippTransferInViewModel.SippTransferAddNewUI(m12700smithersCeaDx_A8, new View.OnClickListener() { // from class: com.moneyfarm.sections.transferin.sipp.SippTransferInViewModel$getSippTransfersDraft$1$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SippTransferInViewModel.this.onAddSIPPTransfer();
                    }
                }));
                mutableLiveData3 = this.this$0.mSippTransfersLiveData;
                mutableLiveData3.setValue(new LiveDataResult.Success(arrayList));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(SippTransferInViewModel sippTransferInViewModel) {
        sippTransferInViewModel.getSippTransfersDraft();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(SippTransferInViewModel sippTransferInViewModel) {
        sippTransferInViewModel.onAddSIPPTransfer();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$7$lambda$6(SippTransferInViewModel sippTransferInViewModel, TransferEntity transferEntity, View view) {
        sippTransferInViewModel.showSippTransferDeletingConfirm(transferEntity.getId());
    }
}
