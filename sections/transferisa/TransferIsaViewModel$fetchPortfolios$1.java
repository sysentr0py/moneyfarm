package com.moneyfarm.sections.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.legacy.PortfolioIdToGoalId;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.sections.transferisa.composables.TransferIsaSelectPortfolioUiState;
import com.salesforce.marketingcloud.push.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransferIsaViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferisa.TransferIsaViewModel$fetchPortfolios$1", f = "TransferIsaViewModel.kt", i = {2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4}, l = {345, 347, 353, 367, 391}, m = "invokeSuspend", n = {"this_$iv", "it$iv", "portfolios", "<unused var>", "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-TransferIsaViewModel$fetchPortfolios$1$1", "this_$iv", "it$iv", "portfolios", "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-TransferIsaViewModel$fetchPortfolios$1$1", "this_$iv", "it$iv", g.h, "$i$f$onLeft", "$i$a$-also-Either$onLeft$1$iv", "$i$a$-onLeft-TransferIsaViewModel$fetchPortfolios$1$2"}, s = {"L$0", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "L$0", "L$2", "L$3", "I$0", "I$1", "I$2", "L$0", "L$2", "L$3", "I$0", "I$1", "I$2"})
/* loaded from: classes11.dex */
public final class TransferIsaViewModel$fetchPortfolios$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ TransferIsaViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferIsaViewModel$fetchPortfolios$1(TransferIsaViewModel transferIsaViewModel, Continuation<? super TransferIsaViewModel$fetchPortfolios$1> continuation) {
        super(2, continuation);
        this.this$0 = transferIsaViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferIsaViewModel$fetchPortfolios$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransferIsaViewModel$fetchPortfolios$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0293, code lost:
    
        if (r0.emit(r4, r24) == r2) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0248, code lost:
    
        if (r3.emit(r5, r24) != r2) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x00b4, code lost:
    
        if (r0 == r2) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x009d, code lost:
    
        if (r0.emit(new com.moneyfarm.domain.entities.LiveDataResult.Loading(false, null, 3, null), r24) == r2) goto L79;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01cb  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        UserDataSource userDataSource;
        Object portfolios;
        Either either;
        TransferIsaViewModel transferIsaViewModel;
        List list;
        Datamanager datamanager;
        Object portfolioIdToGoalId;
        int i;
        int i2;
        Either either2;
        Either either3;
        TransferIsaViewModel transferIsaViewModel2;
        List list2;
        int i3;
        Either either4;
        String portfolioId;
        Either either5;
        MutableStateFlow mutableStateFlow2;
        String selectPortfolioHeadingTitle;
        String selectPortfolioHeadingMarkdown;
        String selectPortfolioTitle;
        String selectPortfolioCtaLabel;
        Iterator it;
        String portfolioId2;
        String portfolioId3;
        String portfolioId4;
        Object obj2;
        String portfolioId5;
        MutableStateFlow mutableStateFlow3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        int i5 = 0;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._selectPortfolioFlow;
            this.label = 1;
        } else if (i4 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i4 == 2) {
                ResultKt.throwOnFailure(obj);
                portfolios = obj;
                either = (Either) portfolios;
                transferIsaViewModel = this.this$0;
                if (either.isRight()) {
                    list = (List) ((Either.Right) either).getValue();
                    try {
                        portfolioId = transferIsaViewModel.getPortfolioId();
                        UUID.fromString(portfolioId);
                        i = 0;
                        i2 = 0;
                        either5 = either;
                        either2 = either5;
                    } catch (Exception e) {
                        datamanager = transferIsaViewModel.datamanager;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                        this.L$1 = transferIsaViewModel;
                        this.L$2 = either;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(either);
                        this.L$4 = list;
                        this.L$5 = SpillingKt.nullOutSpilledVariable(e);
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.label = 3;
                        portfolioIdToGoalId = datamanager.portfolioIdToGoalId(this);
                        if (portfolioIdToGoalId != coroutine_suspended) {
                            i = 0;
                            i2 = 0;
                            either2 = either;
                            either3 = either2;
                            transferIsaViewModel2 = transferIsaViewModel;
                            list2 = list;
                            i3 = 0;
                            either4 = either3;
                        }
                        return coroutine_suspended;
                    }
                    if (!list.isEmpty()) {
                    }
                    mutableStateFlow2 = transferIsaViewModel._selectPortfolioFlow;
                    selectPortfolioHeadingTitle = transferIsaViewModel.getSelectPortfolioHeadingTitle();
                    selectPortfolioHeadingMarkdown = transferIsaViewModel.getSelectPortfolioHeadingMarkdown();
                    selectPortfolioTitle = transferIsaViewModel.getSelectPortfolioTitle();
                    selectPortfolioCtaLabel = transferIsaViewModel.getSelectPortfolioCtaLabel();
                    List list3 = list;
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    it = list3.iterator();
                    while (it.hasNext()) {
                    }
                    LiveDataResult.Success success = new LiveDataResult.Success(new TransferIsaSelectPortfolioUiState(selectPortfolioHeadingTitle, selectPortfolioHeadingMarkdown, selectPortfolioTitle, selectPortfolioCtaLabel, arrayList));
                    this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$1 = either5;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(either2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(list);
                    this.L$4 = null;
                    this.L$5 = null;
                    this.I$0 = i2;
                    this.I$1 = i;
                    this.I$2 = i5;
                    this.label = 4;
                }
                TransferIsaViewModel transferIsaViewModel3 = this.this$0;
                if (either.isLeft()) {
                }
                return Unit.INSTANCE;
            }
            if (i4 != 3) {
                if (i4 != 4) {
                    if (i4 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                either5 = (Either) this.L$1;
                ResultKt.throwOnFailure(obj);
                either = either5;
                TransferIsaViewModel transferIsaViewModel32 = this.this$0;
                if (either.isLeft()) {
                    MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
                    mutableStateFlow3 = transferIsaViewModel32._selectPortfolioFlow;
                    LiveDataResult.Failure failure = new LiveDataResult.Failure(MfErrorEntity.EmptyError.INSTANCE);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$1 = either;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(mfErrorEntity);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.I$2 = 0;
                    this.label = 5;
                }
                return Unit.INSTANCE;
            }
            int i6 = this.I$2;
            int i7 = this.I$1;
            int i8 = this.I$0;
            List list4 = (List) this.L$4;
            Either either6 = (Either) this.L$3;
            Either either7 = (Either) this.L$2;
            TransferIsaViewModel transferIsaViewModel4 = (TransferIsaViewModel) this.L$1;
            Either either8 = (Either) this.L$0;
            ResultKt.throwOnFailure(obj);
            either3 = either8;
            transferIsaViewModel2 = transferIsaViewModel4;
            either4 = either7;
            either2 = either6;
            list2 = list4;
            i2 = i8;
            i = i7;
            i3 = i6;
            portfolioIdToGoalId = obj;
            ApiResult apiResult = (ApiResult) portfolioIdToGoalId;
            if (apiResult instanceof ApiResult.Success) {
                Iterator it2 = ((Iterable) ((ApiResult.Success) apiResult).getValue()).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it2.next();
                    String goalId = ((PortfolioIdToGoalId) obj2).getGoalId();
                    portfolioId5 = transferIsaViewModel2.getPortfolioId();
                    if (Intrinsics.areEqual(goalId, portfolioId5)) {
                        break;
                    }
                }
                PortfolioIdToGoalId portfolioIdToGoalId2 = (PortfolioIdToGoalId) obj2;
                if (portfolioIdToGoalId2 != null) {
                    transferIsaViewModel2.onPortfolioSelected(portfolioIdToGoalId2.getExternalId(), "");
                }
            } else if (!(apiResult instanceof ApiResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            i5 = i3;
            list = list2;
            either5 = either4;
            transferIsaViewModel = transferIsaViewModel2;
            either = either3;
            if (!list.isEmpty()) {
                List list5 = list;
                if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                    Iterator it3 = list5.iterator();
                    while (it3.hasNext()) {
                        String id = ((PortfolioDefinition) it3.next()).getId();
                        portfolioId4 = transferIsaViewModel.getPortfolioId();
                        if (Intrinsics.areEqual(id, portfolioId4)) {
                            break;
                        }
                    }
                }
                transferIsaViewModel.onPortfolioSelected(((PortfolioDefinition) CollectionsKt.first(list)).getId(), "");
            }
            mutableStateFlow2 = transferIsaViewModel._selectPortfolioFlow;
            selectPortfolioHeadingTitle = transferIsaViewModel.getSelectPortfolioHeadingTitle();
            selectPortfolioHeadingMarkdown = transferIsaViewModel.getSelectPortfolioHeadingMarkdown();
            selectPortfolioTitle = transferIsaViewModel.getSelectPortfolioTitle();
            selectPortfolioCtaLabel = transferIsaViewModel.getSelectPortfolioCtaLabel();
            List list32 = list;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list32, 10));
            it = list32.iterator();
            while (it.hasNext()) {
                PortfolioDefinition portfolioDefinition = (PortfolioDefinition) it.next();
                String id2 = portfolioDefinition.getId();
                portfolioId2 = transferIsaViewModel.getPortfolioId();
                if (Intrinsics.areEqual(id2, portfolioId2)) {
                    transferIsaViewModel.onPortfolioSelected(portfolioDefinition.getId(), portfolioDefinition.getName());
                }
                String id3 = portfolioDefinition.getId();
                Iterator it4 = it;
                String name = portfolioDefinition.getName();
                String id4 = portfolioDefinition.getId();
                List list6 = list;
                portfolioId3 = transferIsaViewModel.getPortfolioId();
                arrayList2.add(new TransferIsaSelectPortfolioUiState.Portfolio(id3, name, Intrinsics.areEqual(id4, portfolioId3)));
                it = it4;
                list = list6;
            }
            LiveDataResult.Success success2 = new LiveDataResult.Success(new TransferIsaSelectPortfolioUiState(selectPortfolioHeadingTitle, selectPortfolioHeadingMarkdown, selectPortfolioTitle, selectPortfolioCtaLabel, arrayList2));
            this.L$0 = SpillingKt.nullOutSpilledVariable(either);
            this.L$1 = either5;
            this.L$2 = SpillingKt.nullOutSpilledVariable(either2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(list);
            this.L$4 = null;
            this.L$5 = null;
            this.I$0 = i2;
            this.I$1 = i;
            this.I$2 = i5;
            this.label = 4;
        }
        userDataSource = this.this$0.userDataSource;
        this.label = 2;
        portfolios = userDataSource.getPortfolios(PortfolioTypeEntity.ISA, new PortfolioTypeEntity[0], this);
    }
}
