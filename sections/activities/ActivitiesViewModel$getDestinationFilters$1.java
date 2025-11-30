package com.moneyfarm.sections.activities;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.core.interactors.activities.GetActivitiesUseCase;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.activities.ActivitiesViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ActivitiesViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.activities.ActivitiesViewModel$getDestinationFilters$1", f = "ActivitiesViewModel.kt", i = {}, l = {213}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ActivitiesViewModel$getDestinationFilters$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ ActivitiesViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActivitiesViewModel$getDestinationFilters$1(ActivitiesViewModel activitiesViewModel, Continuation<? super ActivitiesViewModel$getDestinationFilters$1> continuation) {
        super(2, continuation);
        this.this$0 = activitiesViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActivitiesViewModel$getDestinationFilters$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ActivitiesViewModel$getDestinationFilters$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        UserDataSource userDataSource;
        MutableLiveData mutableLiveData2;
        ArrayList emptyList;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableLiveData = this.this$0.mFiltersLiveData;
            userDataSource = this.this$0.userDataSource;
            this.L$0 = mutableLiveData;
            this.label = 1;
            Object accounts = userDataSource.getAccounts(this);
            if (accounts == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableLiveData2 = mutableLiveData;
            obj = accounts;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData2 = (MutableLiveData) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        List list = (List) ((Either) obj).getOrNull();
        if (list == null) {
            emptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (((AccountEntity) obj2).getProduct().getInvestmentType() != PortfolioTypeEntity.PIP) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                List<AccountEntity.PortfolioPreview> portfolioPreviews = ((AccountEntity) it.next()).getPortfolioPreviews();
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(portfolioPreviews, 10));
                for (AccountEntity.PortfolioPreview portfolioPreview : portfolioPreviews) {
                    arrayList3.add(new ActivitiesViewModel.FilterData(portfolioPreview.getId(), portfolioPreview.getName()));
                }
                CollectionsKt.addAll(arrayList2, arrayList3);
            }
            emptyList = arrayList2;
        }
        mutableLiveData2.postValue(CollectionsKt.plus((Collection<? extends ActivitiesViewModel.FilterData>) emptyList, new ActivitiesViewModel.FilterData(GetActivitiesUseCase.AVAILABLE_CASH, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12903getActivityDestinationCashJxLJQgU(), new MfSParam[0]))));
        return Unit.INSTANCE;
    }
}
