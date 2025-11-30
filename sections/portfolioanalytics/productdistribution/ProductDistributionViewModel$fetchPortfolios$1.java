package com.moneyfarm.sections.portfolioanalytics.productdistribution;

import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.onfido.api.client.codec.binary.BaseNCodec;
import io.sentry.SentryBaseEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductDistributionViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolioanalytics.productdistribution.ProductDistributionViewModel$fetchPortfolios$1", f = "ProductDistributionViewModel.kt", i = {2, 3, 3, 4, 4, 5, 5}, l = {73, MenuKt.OutTransitionDuration, BaseNCodec.MIME_CHUNK_SIZE, 79, 81, 84}, m = "invokeSuspend", n = {SentryBaseEvent.JsonKeys.USER, SentryBaseEvent.JsonKeys.USER, "accounts", SentryBaseEvent.JsonKeys.USER, "accounts", SentryBaseEvent.JsonKeys.USER, "accounts"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class ProductDistributionViewModel$fetchPortfolios$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ ProductDistributionViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDistributionViewModel$fetchPortfolios$1(ProductDistributionViewModel productDistributionViewModel, Continuation<? super ProductDistributionViewModel$fetchPortfolios$1> continuation) {
        super(2, continuation);
        this.this$0 = productDistributionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductDistributionViewModel$fetchPortfolios$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductDistributionViewModel$fetchPortfolios$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00ea, code lost:
    
        if (r7.emit(new com.moneyfarm.domain.entities.LiveDataResult.Failure(com.moneyfarm.domain.entities.error.MfErrorEntity.EmptyError.INSTANCE), r6) == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b4, code lost:
    
        if (r7 == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0112, code lost:
    
        if (r7.emit(new com.moneyfarm.domain.entities.LiveDataResult.Failure(com.moneyfarm.domain.entities.error.MfErrorEntity.EmptyError.INSTANCE), r6) != r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        if (r7 == r0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0057, code lost:
    
        if (r7.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r6) == r0) goto L36;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0008. Please report as an issue. */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        UserDataSource userDataSource;
        UserDataSource userDataSource2;
        UserEntity userEntity;
        List list;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                mutableStateFlow = this.this$0._resultFlow;
                this.label = 1;
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                userDataSource = this.this$0.userDataSource;
                this.label = 2;
                obj = userDataSource.getUser(this);
                break;
            case 2:
                ResultKt.throwOnFailure(obj);
                UserEntity userEntity2 = (UserEntity) ((Either) obj).getOrNull();
                userDataSource2 = this.this$0.userDataSource;
                this.L$0 = userEntity2;
                this.label = 3;
                Object accounts = userDataSource2.getAccounts(this);
                if (accounts != coroutine_suspended) {
                    userEntity = userEntity2;
                    obj = accounts;
                    list = (List) ((Either) obj).getOrNull();
                    if (userEntity != null || list == null) {
                        mutableStateFlow2 = this.this$0._resultFlow;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                        this.label = 4;
                        break;
                    } else {
                        this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                        this.label = 5;
                        obj = this.this$0.buildItems(userEntity, list, this);
                        break;
                    }
                }
                return coroutine_suspended;
            case 3:
                UserEntity userEntity3 = (UserEntity) this.L$0;
                ResultKt.throwOnFailure(obj);
                userEntity = userEntity3;
                list = (List) ((Either) obj).getOrNull();
                if (userEntity != null) {
                }
                mutableStateFlow2 = this.this$0._resultFlow;
                this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                this.label = 4;
                break;
            case 4:
            case 6:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            case 5:
                list = (List) this.L$1;
                userEntity = (UserEntity) this.L$0;
                ResultKt.throwOnFailure(obj);
                if (((Boolean) obj).booleanValue()) {
                    this.this$0.onSegmentSelected(true);
                } else {
                    mutableStateFlow3 = this.this$0._resultFlow;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(userEntity);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                    this.label = 6;
                    break;
                }
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
