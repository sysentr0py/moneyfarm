package com.moneyfarm.sections.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import arrow.core.Either;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaRequestEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaResponseEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaSourceEntity;
import com.moneyfarm.domain.entities.transferisa.TransferIsaTransferDetailsEntity;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import com.moneyfarm.domain.repository.TransferIsaRepository;
import com.moneyfarm.domain.repository.UserSignatureRepository;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureUiState;
import com.salesforce.marketingcloud.analytics.stats.b;
import com.salesforce.marketingcloud.push.g;
import java.math.BigDecimal;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransferIsaViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferisa.TransferIsaViewModel$onPostTransfer$1", f = "TransferIsaViewModel.kt", i = {0, 1, 2, 2, 2, 2, 2, 2, 2}, l = {782, 803, 845}, m = "invokeSuspend", n = {"neededPermission", "neededPermission", "neededPermission", "this_$iv", "it$iv", g.h, "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-TransferIsaViewModel$onPostTransfer$1$6"}, s = {"L$0", "L$0", "L$0", "L$1", "L$3", "L$4", "I$0", "I$1", "I$2"})
/* loaded from: classes11.dex */
public final class TransferIsaViewModel$onPostTransfer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type $previousYearContributionType;
    final /* synthetic */ UserSignatureEntity $signature;
    final /* synthetic */ TransferIsaSourceEntity.AccountDetails.Type $transferType;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ TransferIsaViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferIsaViewModel$onPostTransfer$1(TransferIsaViewModel transferIsaViewModel, UserSignatureEntity userSignatureEntity, TransferIsaSourceEntity.AccountDetails.Type type, TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type type2, Continuation<? super TransferIsaViewModel$onPostTransfer$1> continuation) {
        super(2, continuation);
        this.this$0 = transferIsaViewModel;
        this.$signature = userSignatureEntity;
        this.$transferType = type;
        this.$previousYearContributionType = type2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferIsaViewModel$onPostTransfer$1(this.this$0, this.$signature, this.$transferType, this.$previousYearContributionType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransferIsaViewModel$onPostTransfer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x00ef, code lost:
    
        if (r5 == r1) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0162, code lost:
    
        if (r16 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0253, code lost:
    
        if (r4 != r1) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a0  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        UserSignatureEntity.Permission permission;
        UserSignatureRepository userSignatureRepository;
        Object postUserSignatureAddPermissions;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        String signatureAlertInfoMessage;
        TransferIsaRepository transferIsaRepository;
        ProviderEntity provider;
        ProviderEntity provider2;
        String reference;
        BigDecimal totalValue;
        BigDecimal ytdContribution;
        String portfolioId;
        TransferIsaTransferDetailsEntity.Type type;
        BigDecimal previousYearContribution;
        TransferIsaTransferDetailsEntity.PartialTransferDetails partialTransferDetails;
        Object postTransfer;
        MutableStateFlow mutableStateFlow3;
        Object obj2;
        TransferIsaSignatureUiState transferIsaSignatureUiState;
        Either either;
        SavedStateHandle savedStateHandle;
        MutableStateFlow mutableStateFlow4;
        Object value3;
        Channel channel;
        Either either2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        TransferIsaSignatureUiState.InternalState.AlreadySigned alreadySigned = null;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.this$0.getSignatureFlow().getValue().getAlert().getStyle(), AlertStyle.Error.INSTANCE)) {
                mutableStateFlow2 = this.this$0._signatureFlow;
                TransferIsaViewModel transferIsaViewModel = this.this$0;
                do {
                    value2 = mutableStateFlow2.getValue();
                    signatureAlertInfoMessage = transferIsaViewModel.getSignatureAlertInfoMessage();
                } while (!mutableStateFlow2.compareAndSet(value2, TransferIsaSignatureUiState.copy$default((TransferIsaSignatureUiState) value2, null, null, null, new TransferIsaSignatureUiState.AlertData(null, signatureAlertInfoMessage, AlertStyle.Info.INSTANCE), null, false, false, 119, null)));
            }
            mutableStateFlow = this.this$0._signatureFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, TransferIsaSignatureUiState.copy$default((TransferIsaSignatureUiState) value, null, null, null, null, null, true, false, 31, null)));
            permission = UserSignatureEntity.Permission.IsaTransfer;
            if (!this.$signature.getPermissions().contains(permission.getKey())) {
                userSignatureRepository = this.this$0.userSignatureRepository;
                this.L$0 = permission;
                this.label = 1;
                postUserSignatureAddPermissions = userSignatureRepository.postUserSignatureAddPermissions(UserSignatureEntity.INSTANCE.getPermissions(permission), this);
            }
            transferIsaRepository = this.this$0.transferIsaRepository;
            provider = this.this$0.getProvider();
            String id = provider == null ? provider.getId() : null;
            provider2 = this.this$0.getProvider();
            TransferIsaSourceEntity.Provider provider3 = new TransferIsaSourceEntity.Provider(id, provider2 == null ? provider2.getName() : null);
            reference = this.this$0.getReference();
            if (reference != null || (r10 = StringsKt.trim((CharSequence) reference).toString()) == null) {
                String str = "";
            }
            totalValue = this.this$0.getTotalValue();
            if (totalValue == null) {
                totalValue = BigDecimal.ZERO;
            }
            Intrinsics.checkNotNull(totalValue);
            BigDecimal bigDecimal = totalValue;
            ytdContribution = this.this$0.getYtdContribution();
            if (ytdContribution == null) {
                ytdContribution = BigDecimal.ZERO;
            }
            Intrinsics.checkNotNull(ytdContribution);
            TransferIsaSourceEntity transferIsaSourceEntity = new TransferIsaSourceEntity(provider3, new TransferIsaSourceEntity.AccountDetails(str, bigDecimal, ytdContribution, this.$transferType));
            portfolioId = this.this$0.getPortfolioId();
            String str2 = portfolioId != null ? portfolioId : "";
            if (!this.this$0.isFullTransferSelected()) {
                type = TransferIsaTransferDetailsEntity.Type.Full;
            } else {
                type = TransferIsaTransferDetailsEntity.Type.Partial;
            }
            if (this.this$0.isFullTransferSelected()) {
                TransferIsaTransferDetailsEntity.PartialTransferDetails.CurrentYearContributionToTransfer currentYearContributionToTransfer = TransferIsaTransferDetailsEntity.PartialTransferDetails.CurrentYearContributionToTransfer.Total;
                TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type type2 = this.$previousYearContributionType;
                Intrinsics.checkNotNull(type2);
                previousYearContribution = this.this$0.getPreviousYearContribution();
                partialTransferDetails = new TransferIsaTransferDetailsEntity.PartialTransferDetails(currentYearContributionToTransfer, new TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer(type2, (previousYearContribution == null || this.$previousYearContributionType != TransferIsaTransferDetailsEntity.PartialTransferDetails.PreviousYearContributionToTransfer.Type.Partial) ? null : previousYearContribution));
            } else {
                partialTransferDetails = null;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(permission);
            this.label = 2;
            postTransfer = transferIsaRepository.postTransfer(new TransferIsaRequestEntity(transferIsaSourceEntity, str2, new TransferIsaTransferDetailsEntity(type, partialTransferDetails)), this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    either2 = (Either) this.L$2;
                    ResultKt.throwOnFailure(obj);
                    either = either2;
                    TransferIsaViewModel transferIsaViewModel2 = this.this$0;
                    if (either.isLeft()) {
                        invokeSuspend$emitFailure(transferIsaViewModel2);
                    }
                    return Unit.INSTANCE;
                }
                permission = (UserSignatureEntity.Permission) this.L$0;
                ResultKt.throwOnFailure(obj);
                postTransfer = obj;
                either = (Either) postTransfer;
                TransferIsaViewModel transferIsaViewModel3 = this.this$0;
                if (either.isRight()) {
                    TransferIsaResponseEntity transferIsaResponseEntity = (TransferIsaResponseEntity) ((Either.Right) either).getValue();
                    savedStateHandle = transferIsaViewModel3.savedStateHandle;
                    savedStateHandle.set(TransferIsaViewModel.PARAM_DOCUMENT_ID, transferIsaResponseEntity.getDocumentKey());
                    mutableStateFlow4 = transferIsaViewModel3._signatureFlow;
                    do {
                        value3 = mutableStateFlow4.getValue();
                    } while (!mutableStateFlow4.compareAndSet(value3, TransferIsaSignatureUiState.copy$default((TransferIsaSignatureUiState) value3, null, null, null, null, null, false, false, 95, null)));
                    channel = transferIsaViewModel3.transferCompletedChannel;
                    Unit unit = Unit.INSTANCE;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(permission);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$2 = either;
                    this.L$3 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$4 = SpillingKt.nullOutSpilledVariable(transferIsaResponseEntity);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.label = 3;
                    if (channel.send(unit, this) != coroutine_suspended) {
                        either2 = either;
                        either = either2;
                    }
                    return coroutine_suspended;
                }
                TransferIsaViewModel transferIsaViewModel22 = this.this$0;
                if (either.isLeft()) {
                }
                return Unit.INSTANCE;
            }
            permission = (UserSignatureEntity.Permission) this.L$0;
            ResultKt.throwOnFailure(obj);
            postUserSignatureAddPermissions = obj;
        }
        Either either3 = (Either) postUserSignatureAddPermissions;
        TransferIsaViewModel transferIsaViewModel4 = this.this$0;
        UserSignatureEntity userSignatureEntity = this.$signature;
        if (either3.isRight()) {
            mutableStateFlow3 = transferIsaViewModel4._signatureFlow;
            while (true) {
                Object value4 = mutableStateFlow3.getValue();
                TransferIsaSignatureUiState transferIsaSignatureUiState2 = (TransferIsaSignatureUiState) value4;
                TransferIsaSignatureUiState.InternalState internalState = transferIsaSignatureUiState2.getInternalState();
                TransferIsaSignatureUiState.InternalState.AlreadySigned alreadySigned2 = internalState instanceof TransferIsaSignatureUiState.InternalState.AlreadySigned ? (TransferIsaSignatureUiState.InternalState.AlreadySigned) internalState : alreadySigned;
                if (alreadySigned2 != null) {
                    obj2 = value4;
                    transferIsaSignatureUiState = transferIsaSignatureUiState2;
                    transferIsaSignatureUiState2 = TransferIsaSignatureUiState.copy$default(transferIsaSignatureUiState, null, null, null, null, TransferIsaSignatureUiState.InternalState.AlreadySigned.copy$default(alreadySigned2, UserSignatureEntity.copy$default(userSignatureEntity, null, null, null, CollectionsKt.plus((Collection<? extends String>) userSignatureEntity.getPermissions(), permission.getKey()), 7, null), null, null, null, 14, null), false, false, b.o, null);
                } else {
                    obj2 = value4;
                }
                transferIsaSignatureUiState = transferIsaSignatureUiState2;
                if (mutableStateFlow3.compareAndSet(obj2, transferIsaSignatureUiState)) {
                    break;
                }
                alreadySigned = null;
            }
        }
        TransferIsaViewModel transferIsaViewModel5 = this.this$0;
        if (either3.isLeft()) {
            invokeSuspend$emitFailure(transferIsaViewModel5);
            return Unit.INSTANCE;
        }
        transferIsaRepository = this.this$0.transferIsaRepository;
        provider = this.this$0.getProvider();
        if (provider == null) {
        }
        provider2 = this.this$0.getProvider();
        TransferIsaSourceEntity.Provider provider32 = new TransferIsaSourceEntity.Provider(id, provider2 == null ? provider2.getName() : null);
        reference = this.this$0.getReference();
        if (reference != null) {
        }
        String str3 = "";
        totalValue = this.this$0.getTotalValue();
        if (totalValue == null) {
        }
        Intrinsics.checkNotNull(totalValue);
        BigDecimal bigDecimal2 = totalValue;
        ytdContribution = this.this$0.getYtdContribution();
        if (ytdContribution == null) {
        }
        Intrinsics.checkNotNull(ytdContribution);
        TransferIsaSourceEntity transferIsaSourceEntity2 = new TransferIsaSourceEntity(provider32, new TransferIsaSourceEntity.AccountDetails(str3, bigDecimal2, ytdContribution, this.$transferType));
        portfolioId = this.this$0.getPortfolioId();
        if (portfolioId != null) {
        }
        if (!this.this$0.isFullTransferSelected()) {
        }
        if (this.this$0.isFullTransferSelected()) {
        }
        this.L$0 = SpillingKt.nullOutSpilledVariable(permission);
        this.label = 2;
        postTransfer = transferIsaRepository.postTransfer(new TransferIsaRequestEntity(transferIsaSourceEntity2, str2, new TransferIsaTransferDetailsEntity(type, partialTransferDetails)), this);
    }

    private static final void invokeSuspend$emitFailure(TransferIsaViewModel transferIsaViewModel) {
        MutableStateFlow mutableStateFlow;
        Object value;
        String signatureAlertErrorPostTransferTitle;
        String signatureAlertErrorPostTransferMessage;
        mutableStateFlow = transferIsaViewModel._signatureFlow;
        do {
            value = mutableStateFlow.getValue();
            signatureAlertErrorPostTransferTitle = transferIsaViewModel.getSignatureAlertErrorPostTransferTitle();
            signatureAlertErrorPostTransferMessage = transferIsaViewModel.getSignatureAlertErrorPostTransferMessage();
        } while (!mutableStateFlow.compareAndSet(value, TransferIsaSignatureUiState.copy$default((TransferIsaSignatureUiState) value, null, null, null, new TransferIsaSignatureUiState.AlertData(signatureAlertErrorPostTransferTitle, signatureAlertErrorPostTransferMessage, AlertStyle.Error.INSTANCE), null, false, false, 87, null)));
    }
}
