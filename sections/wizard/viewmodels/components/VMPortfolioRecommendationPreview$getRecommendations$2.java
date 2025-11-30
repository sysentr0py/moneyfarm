package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPortfolioRecommendationPreview.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioRecommendationPreview$getRecommendations$2", f = "VMPortfolioRecommendationPreview.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {411, 479, 490}, m = "invokeSuspend", n = {"$this$launch", "models", "loading", "$this$launch", "models", "loading", "this_$iv", "availableThemes", Constants.LOW, "medium", Constants.HIGH, "sustainability", "$i$f$fold", "$i$a$-fold-VMPortfolioRecommendationPreview$getRecommendations$2$2", "$this$launch", "models", "loading", "this_$iv", "availableThemes", Constants.LOW, "medium", Constants.HIGH, "sustainability", "$i$f$fold", "$i$a$-fold-VMPortfolioRecommendationPreview$getRecommendations$2$2"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1"})
/* loaded from: classes11.dex */
public final class VMPortfolioRecommendationPreview$getRecommendations$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.BooleanRef $failed;
    final /* synthetic */ Function0<Unit> $onRetry;
    final /* synthetic */ Ref.ObjectRef<NotificationType> $step1Type;
    final /* synthetic */ Ref.ObjectRef<NotificationType> $step2Type;
    final /* synthetic */ Ref.ObjectRef<NotificationType> $step3Type;
    final /* synthetic */ Ref.ObjectRef<NotificationType> $step4Type;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    final /* synthetic */ VMPortfolioRecommendationPreview this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPortfolioRecommendationPreview$getRecommendations$2(VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview, Ref.ObjectRef<NotificationType> objectRef, Ref.ObjectRef<NotificationType> objectRef2, Ref.ObjectRef<NotificationType> objectRef3, Ref.BooleanRef booleanRef, Ref.ObjectRef<NotificationType> objectRef4, Function0<Unit> function0, Continuation<? super VMPortfolioRecommendationPreview$getRecommendations$2> continuation) {
        super(2, continuation);
        this.this$0 = vMPortfolioRecommendationPreview;
        this.$step1Type = objectRef;
        this.$step2Type = objectRef2;
        this.$step3Type = objectRef3;
        this.$failed = booleanRef;
        this.$step4Type = objectRef4;
        this.$onRetry = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VMPortfolioRecommendationPreview$getRecommendations$2 vMPortfolioRecommendationPreview$getRecommendations$2 = new VMPortfolioRecommendationPreview$getRecommendations$2(this.this$0, this.$step1Type, this.$step2Type, this.$step3Type, this.$failed, this.$step4Type, this.$onRetry, continuation);
        vMPortfolioRecommendationPreview$getRecommendations$2.L$0 = obj;
        return vMPortfolioRecommendationPreview$getRecommendations$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPortfolioRecommendationPreview$getRecommendations$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x022b, code lost:
    
        if (r2 == r1) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01e2  */
    /* JADX WARN: Type inference failed for: r4v14, types: [java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        Deferred async$default;
        Object recommendations$getThemes;
        ArrayList arrayList;
        Set set;
        Deferred deferred;
        Either either;
        Function0<Unit> function0;
        Deferred async$default2;
        Deferred async$default3;
        Deferred async$default4;
        Deferred async$default5;
        int i2;
        int i3;
        Deferred deferred2;
        Deferred deferred3;
        VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview;
        List list;
        Deferred deferred4;
        Ref.BooleanRef booleanRef;
        List list2;
        Object recommendations$onSuccess;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        if (i4 == 0) {
            i = 3;
            ResultKt.throwOnFailure(obj);
            List<VMPortfolioRecommendationPreview.PortfolioModelParam> portfolioModels = this.this$0.getPortfolioModels();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : portfolioModels) {
                set = VMPortfolioRecommendationPreview.suitableStatuses;
                if (set.contains(((VMPortfolioRecommendationPreview.PortfolioModelParam) obj2).getStatus())) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = arrayList2;
            async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, CoroutineStart.LAZY, new VMPortfolioRecommendationPreview$getRecommendations$2$loading$1(this.this$0, this.$step1Type, this.$step2Type, this.$step3Type, this.$failed, this.$step4Type, this.$onRetry, null), 1, null);
            this.L$0 = coroutineScope;
            this.L$1 = arrayList3;
            this.L$2 = async$default;
            this.label = 1;
            recommendations$getThemes = VMPortfolioRecommendationPreview.getRecommendations$getThemes(this.this$0, this);
            if (recommendations$getThemes != coroutine_suspended) {
                arrayList = arrayList3;
            }
            return coroutine_suspended;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            i3 = this.I$1;
            i2 = this.I$0;
            async$default5 = (Deferred) this.L$11;
            deferred4 = (Deferred) this.L$10;
            deferred3 = (Deferred) this.L$9;
            deferred2 = (Deferred) this.L$8;
            list2 = (List) this.L$7;
            function0 = (Function0) this.L$6;
            vMPortfolioRecommendationPreview = (VMPortfolioRecommendationPreview) this.L$5;
            booleanRef = (Ref.BooleanRef) this.L$4;
            either = (Either) this.L$3;
            i = 3;
            deferred = (Deferred) this.L$2;
            list = (List) this.L$1;
            ResultKt.throwOnFailure(obj);
            if (!booleanRef.element) {
                VMPortfolioRecommendationPreview.getRecommendations$onFailed(vMPortfolioRecommendationPreview, function0);
            } else {
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(list);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred);
                this.L$3 = SpillingKt.nullOutSpilledVariable(either);
                this.L$4 = SpillingKt.nullOutSpilledVariable(list2);
                this.L$5 = SpillingKt.nullOutSpilledVariable(deferred2);
                this.L$6 = SpillingKt.nullOutSpilledVariable(deferred3);
                this.L$7 = SpillingKt.nullOutSpilledVariable(deferred4);
                this.L$8 = SpillingKt.nullOutSpilledVariable(async$default5);
                this.L$9 = null;
                this.L$10 = null;
                this.L$11 = null;
                this.I$0 = i2;
                this.I$1 = i3;
                this.label = i;
                recommendations$onSuccess = VMPortfolioRecommendationPreview.getRecommendations$onSuccess(vMPortfolioRecommendationPreview, function0, this);
            }
            return Unit.INSTANCE;
        }
        i = 3;
        async$default = (Deferred) this.L$2;
        ?? r4 = (List) this.L$1;
        ResultKt.throwOnFailure(obj);
        arrayList = r4;
        recommendations$getThemes = obj;
        deferred = async$default;
        either = (Either) recommendations$getThemes;
        Ref.BooleanRef booleanRef2 = this.$failed;
        VMPortfolioRecommendationPreview vMPortfolioRecommendationPreview2 = this.this$0;
        function0 = this.$onRetry;
        if (either instanceof Either.Right) {
            List list3 = (List) ((Either.Right) either).getValue();
            async$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, CoroutineStart.LAZY, new VMPortfolioRecommendationPreview$getRecommendations$2$2$low$1(arrayList, vMPortfolioRecommendationPreview2, list3, booleanRef2, null), 1, null);
            async$default3 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, CoroutineStart.LAZY, new VMPortfolioRecommendationPreview$getRecommendations$2$2$medium$1(arrayList, vMPortfolioRecommendationPreview2, list3, booleanRef2, null), 1, null);
            async$default4 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, CoroutineStart.LAZY, new VMPortfolioRecommendationPreview$getRecommendations$2$2$high$1(arrayList, vMPortfolioRecommendationPreview2, list3, booleanRef2, null), 1, null);
            async$default5 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, CoroutineStart.LAZY, new VMPortfolioRecommendationPreview$getRecommendations$2$2$sustainability$1(vMPortfolioRecommendationPreview2, null), 1, null);
            Deferred[] deferredArr = new Deferred[5];
            i2 = 0;
            deferredArr[0] = deferred;
            deferredArr[1] = async$default2;
            deferredArr[2] = async$default3;
            deferredArr[i] = async$default4;
            deferredArr[4] = async$default5;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(arrayList);
            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred);
            this.L$3 = SpillingKt.nullOutSpilledVariable(either);
            this.L$4 = booleanRef2;
            this.L$5 = vMPortfolioRecommendationPreview2;
            this.L$6 = function0;
            this.L$7 = SpillingKt.nullOutSpilledVariable(list3);
            this.L$8 = SpillingKt.nullOutSpilledVariable(async$default2);
            this.L$9 = SpillingKt.nullOutSpilledVariable(async$default3);
            this.L$10 = SpillingKt.nullOutSpilledVariable(async$default4);
            this.L$11 = SpillingKt.nullOutSpilledVariable(async$default5);
            this.I$0 = 0;
            this.I$1 = 0;
            this.label = 2;
            if (AwaitKt.awaitAll(deferredArr, this) != coroutine_suspended) {
                i3 = 0;
                deferred2 = async$default2;
                deferred3 = async$default3;
                vMPortfolioRecommendationPreview = vMPortfolioRecommendationPreview2;
                list = arrayList;
                deferred4 = async$default4;
                booleanRef = booleanRef2;
                list2 = list3;
                if (!booleanRef.element) {
                }
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
        if (either instanceof Either.Left) {
            booleanRef2.element = true;
            return Unit.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
