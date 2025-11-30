package com.moneyfarm.sections.quickactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.quickactions.XODiscoveryPickerUIModel;
import com.salesforce.marketingcloud.push.g;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XODiscoveryPickerSheetViewModel.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetViewModel$produceListItems$1", f = "XODiscoveryPickerSheetViewModel.kt", i = {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4}, l = {42, 50, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG, 59, ConstraintLayout.LayoutParams.Table.LAYOUT_GONE_MARGIN_BASELINE}, m = "invokeSuspend", n = {"$this$channelFlow", "$this$channelFlow", "accountsDeferred", "applicationsDeferred", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-XODiscoveryPickerSheetViewModel$produceListItems$1$1", "$this$channelFlow", "accountsDeferred", "applicationsDeferred", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u240", "accounts", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-XODiscoveryPickerSheetViewModel$produceListItems$1$1", "$this$channelFlow", "accountsDeferred", "applicationsDeferred", "this_$iv", "accounts", "applications", "applicationItems", "$i$f$fold", "$i$a$-fold-XODiscoveryPickerSheetViewModel$produceListItems$1$3", "$this$channelFlow", "accountsDeferred", "applicationsDeferred", "this_$iv", g.h, "$i$f$fold", "$i$a$-fold-XODiscoveryPickerSheetViewModel$produceListItems$1$2"}, s = {"L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$6", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class XODiscoveryPickerSheetViewModel$produceListItems$1 extends SuspendLambda implements Function2<ProducerScope<? super LiveDataResult<List<? extends XODiscoveryPickerUIModel.Item>>>, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    int label;
    final /* synthetic */ XODiscoveryPickerSheetViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XODiscoveryPickerSheetViewModel$produceListItems$1(XODiscoveryPickerSheetViewModel xODiscoveryPickerSheetViewModel, Continuation<? super XODiscoveryPickerSheetViewModel$produceListItems$1> continuation) {
        super(2, continuation);
        this.this$0 = xODiscoveryPickerSheetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        XODiscoveryPickerSheetViewModel$produceListItems$1 xODiscoveryPickerSheetViewModel$produceListItems$1 = new XODiscoveryPickerSheetViewModel$produceListItems$1(this.this$0, continuation);
        xODiscoveryPickerSheetViewModel$produceListItems$1.L$0 = obj;
        return xODiscoveryPickerSheetViewModel$produceListItems$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(ProducerScope<? super LiveDataResult<List<? extends XODiscoveryPickerUIModel.Item>>> producerScope, Continuation<? super Unit> continuation) {
        return invoke2((ProducerScope<? super LiveDataResult<List<XODiscoveryPickerUIModel.Item>>>) producerScope, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(ProducerScope<? super LiveDataResult<List<XODiscoveryPickerUIModel.Item>>> producerScope, Continuation<? super Unit> continuation) {
        return ((XODiscoveryPickerSheetViewModel$produceListItems$1) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:2|(1:(1:(1:(4:(1:(1:9)(2:14|15))(1:16)|10|11|12)(7:17|18|19|20|21|22|(1:24)(2:27|(1:29)(2:31|32))))(8:36|37|38|39|40|41|(4:43|21|22|(0)(0))|26))(1:55))(1:64)|56|57|58|(4:60|40|41|(0))|26) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x01e6, code lost:
    
        if (r0.collect(r12, r22) == r3) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0229, code lost:
    
        if (r2.send(r5, r22) == r3) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0176, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0177, code lost:
    
        r8 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00bb, code lost:
    
        if (r2.send(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r22) == r3) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0150  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v13, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r7v19, types: [arrow.core.raise.DefaultRaise] */
    /* JADX WARN: Type inference failed for: r7v20 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Deferred async$default;
        Deferred async$default2;
        Deferred deferred;
        Object await;
        Deferred deferred2;
        DefaultRaise defaultRaise;
        int i;
        int i2;
        int i3;
        Raise raise;
        Raise raise2;
        Deferred deferred3;
        int i4;
        List list;
        Object await2;
        Either.Left left;
        final List produceApplicationItems;
        Flow producePortfolioItems;
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        DefaultRaise defaultRaise2 = 1;
        try {
            if (i5 == 0) {
                ResultKt.throwOnFailure(obj);
                this.L$0 = producerScope;
                this.label = 1;
            } else if (i5 == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i5 == 2) {
                    int i6 = this.I$3;
                    int i7 = this.I$2;
                    int i8 = this.I$1;
                    int i9 = this.I$0;
                    Raise raise3 = (Raise) this.L$5;
                    Raise raise4 = (Raise) this.L$4;
                    defaultRaise = (DefaultRaise) this.L$3;
                    deferred2 = (Deferred) this.L$2;
                    Deferred deferred4 = (Deferred) this.L$1;
                    try {
                        try {
                            ResultKt.throwOnFailure(obj);
                            i2 = i7;
                            raise = raise4;
                            i3 = i9;
                            i4 = i8;
                            raise2 = raise3;
                            deferred3 = deferred4;
                            i = i6;
                            await = obj;
                        } catch (RaiseCancellationException e) {
                            e = e;
                            async$default = deferred4;
                            defaultRaise2 = defaultRaise;
                            deferred = deferred2;
                            defaultRaise2.complete();
                            left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                            XODiscoveryPickerSheetViewModel xODiscoveryPickerSheetViewModel = this.this$0;
                            if (!(left instanceof Either.Right)) {
                            }
                        }
                        try {
                            list = (List) raise2.bind((Either) await);
                            this.L$0 = producerScope;
                            this.L$1 = SpillingKt.nullOutSpilledVariable(deferred3);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
                            this.L$3 = defaultRaise;
                            this.L$4 = SpillingKt.nullOutSpilledVariable(raise);
                            this.L$5 = raise;
                            this.L$6 = list;
                            this.I$0 = i3;
                            this.I$1 = i4;
                            this.I$2 = i2;
                            this.I$3 = i;
                            this.label = 3;
                            await2 = deferred2.await(this);
                        } catch (RaiseCancellationException e2) {
                            e = e2;
                            async$default = deferred3;
                            defaultRaise2 = defaultRaise;
                            deferred = deferred2;
                            defaultRaise2.complete();
                            left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                            XODiscoveryPickerSheetViewModel xODiscoveryPickerSheetViewModel2 = this.this$0;
                            if (!(left instanceof Either.Right)) {
                            }
                        }
                        if (await2 != coroutine_suspended) {
                            async$default = deferred3;
                            defaultRaise2 = defaultRaise;
                            deferred = deferred2;
                            Pair pair = TuplesKt.to(list, (List) raise.bind((Either) await2));
                            defaultRaise2.complete();
                            left = new Either.Right(pair);
                            XODiscoveryPickerSheetViewModel xODiscoveryPickerSheetViewModel22 = this.this$0;
                            if (!(left instanceof Either.Right)) {
                            }
                        }
                        return coroutine_suspended;
                    } catch (Throwable th) {
                        th = th;
                        defaultRaise2 = defaultRaise;
                        defaultRaise2.complete();
                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                    }
                }
                if (i5 == 3) {
                    list = (List) this.L$6;
                    raise = (Raise) this.L$5;
                    defaultRaise2 = (DefaultRaise) this.L$3;
                    deferred = (Deferred) this.L$2;
                    async$default = (Deferred) this.L$1;
                    try {
                        ResultKt.throwOnFailure(obj);
                        await2 = obj;
                        defaultRaise2 = defaultRaise2;
                        Pair pair2 = TuplesKt.to(list, (List) raise.bind((Either) await2));
                        defaultRaise2.complete();
                        left = new Either.Right(pair2);
                    } catch (RaiseCancellationException e3) {
                        e = e3;
                        defaultRaise2.complete();
                        left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise2));
                        XODiscoveryPickerSheetViewModel xODiscoveryPickerSheetViewModel222 = this.this$0;
                        if (!(left instanceof Either.Right)) {
                        }
                    }
                    XODiscoveryPickerSheetViewModel xODiscoveryPickerSheetViewModel2222 = this.this$0;
                    if (!(left instanceof Either.Right)) {
                        Pair pair3 = (Pair) ((Either.Right) left).getValue();
                        List list2 = (List) pair3.component1();
                        List list3 = (List) pair3.component2();
                        produceApplicationItems = xODiscoveryPickerSheetViewModel2222.produceApplicationItems(list3);
                        producePortfolioItems = xODiscoveryPickerSheetViewModel2222.producePortfolioItems(list2);
                        FlowCollector flowCollector = new FlowCollector() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetViewModel$produceListItems$1$3$1
                            @Override // kotlinx.coroutines.flow.FlowCollector
                            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                                return emit((List<? extends XODiscoveryPickerUIModel.Item>) obj2, (Continuation<? super Unit>) continuation);
                            }

                            public final Object emit(List<? extends XODiscoveryPickerUIModel.Item> list4, Continuation<? super Unit> continuation) {
                                Object send = producerScope.send(new LiveDataResult.Success(CollectionsKt.plus((Collection) list4, (Iterable) produceApplicationItems)), continuation);
                                return send == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? send : Unit.INSTANCE;
                            }
                        };
                        this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(left);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(list2);
                        this.L$5 = SpillingKt.nullOutSpilledVariable(list3);
                        this.L$6 = SpillingKt.nullOutSpilledVariable(produceApplicationItems);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 4;
                    } else if (left instanceof Either.Left) {
                        MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) left).getValue();
                        LiveDataResult.Failure failure = new LiveDataResult.Failure(mfErrorEntity);
                        this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
                        this.L$2 = SpillingKt.nullOutSpilledVariable(deferred);
                        this.L$3 = SpillingKt.nullOutSpilledVariable(left);
                        this.L$4 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                        this.L$5 = null;
                        this.L$6 = null;
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 5;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    if (i5 == 4) {
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
            }
            ProducerScope producerScope2 = producerScope;
            async$default = BuildersKt__Builders_commonKt.async$default(producerScope2, null, null, new XODiscoveryPickerSheetViewModel$produceListItems$1$accountsDeferred$1(this.this$0, null), 3, null);
            async$default2 = BuildersKt__Builders_commonKt.async$default(producerScope2, null, null, new XODiscoveryPickerSheetViewModel$produceListItems$1$applicationsDeferred$1(this.this$0, null), 3, null);
            defaultRaise2 = new DefaultRaise(false);
            DefaultRaise defaultRaise3 = defaultRaise2;
            this.L$0 = producerScope;
            this.L$1 = SpillingKt.nullOutSpilledVariable(async$default);
            this.L$2 = async$default2;
            this.L$3 = defaultRaise2;
            this.L$4 = defaultRaise3;
            this.L$5 = defaultRaise3;
            this.I$0 = 0;
            this.I$1 = 0;
            this.I$2 = 0;
            this.I$3 = 0;
            this.label = 2;
            await = async$default.await(this);
            if (await != coroutine_suspended) {
                deferred2 = async$default2;
                defaultRaise = defaultRaise2;
                i = 0;
                i2 = 0;
                i3 = 0;
                raise = defaultRaise3;
                raise2 = raise;
                deferred3 = async$default;
                i4 = 0;
                list = (List) raise2.bind((Either) await);
                this.L$0 = producerScope;
                this.L$1 = SpillingKt.nullOutSpilledVariable(deferred3);
                this.L$2 = SpillingKt.nullOutSpilledVariable(deferred2);
                this.L$3 = defaultRaise;
                this.L$4 = SpillingKt.nullOutSpilledVariable(raise);
                this.L$5 = raise;
                this.L$6 = list;
                this.I$0 = i3;
                this.I$1 = i4;
                this.I$2 = i2;
                this.I$3 = i;
                this.label = 3;
                await2 = deferred2.await(this);
                if (await2 != coroutine_suspended) {
                }
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
