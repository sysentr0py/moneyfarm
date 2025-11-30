package com.moneyfarm.sections.packages;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.packages.PackageEntity;
import com.salesforce.marketingcloud.push.g;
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
/* compiled from: PackagesViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.packages.PackagesViewModel$fetchPackages$1", f = "PackagesViewModel.kt", i = {2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {43, 45, 46, 47}, m = "invokeSuspend", n = {"this_$iv", "it$iv", g.h, "$i$f$onLeft", "$i$a$-also-Either$onLeft$1$iv", "$i$a$-onLeft-PackagesViewModel$fetchPackages$1$1", "this_$iv", "it$iv", g.h, "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-PackagesViewModel$fetchPackages$1$2"}, s = {"L$0", "L$2", "L$3", "I$0", "I$1", "I$2", "L$0", "L$2", "L$3", "I$0", "I$1", "I$2"})
/* loaded from: classes10.dex */
public final class PackagesViewModel$fetchPackages$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ PackagesViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackagesViewModel$fetchPackages$1(PackagesViewModel packagesViewModel, Continuation<? super PackagesViewModel$fetchPackages$1> continuation) {
        super(2, continuation);
        this.this$0 = packagesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PackagesViewModel$fetchPackages$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PackagesViewModel$fetchPackages$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00fc, code lost:
    
        if (r4.emit(r5, r8) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00fe, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00bb, code lost:
    
        if (r9.emit(r5, r8) == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007a, code lost:
    
        if (r9 == r0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0067, code lost:
    
        if (r9.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(true, null, 2, null), r8) == r0) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00c6  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Either either;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._uiStateFlow;
            this.label = 1;
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    either = (Either) obj;
                    PackagesViewModel packagesViewModel = this.this$0;
                    if (either.isLeft()) {
                        MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
                        mutableStateFlow2 = packagesViewModel._uiStateFlow;
                        LiveDataResult.Failure failure = new LiveDataResult.Failure(mfErrorEntity);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        this.L$1 = either;
                        this.L$2 = SpillingKt.nullOutSpilledVariable(either);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.label = 3;
                    }
                    PackagesViewModel packagesViewModel2 = this.this$0;
                    if (either.isRight()) {
                    }
                    return Unit.INSTANCE;
                }
                if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                either = (Either) this.L$1;
                ResultKt.throwOnFailure(obj);
                PackagesViewModel packagesViewModel22 = this.this$0;
                if (either.isRight()) {
                    List<PackageEntity> list = (List) ((Either.Right) either).getValue();
                    mutableStateFlow3 = packagesViewModel22._uiStateFlow;
                    LiveDataResult.Success success = new LiveDataResult.Success(packagesViewModel22.toUiState(list));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$1 = either;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(list);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.label = 4;
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.label = 2;
        obj = this.this$0.getRepository().getPackages(this);
    }
}
