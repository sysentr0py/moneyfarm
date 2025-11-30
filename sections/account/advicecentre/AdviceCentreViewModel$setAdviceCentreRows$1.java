package com.moneyfarm.sections.account.advicecentre;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.user.RequiredActionEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.account.advicecentre.AdviceCentreViewModel;
import com.moneyfarm.sections.account.advicecentre.models.AbsRow;
import com.moneyfarm.sections.account.advicecentre.models.ContactUsRow;
import com.moneyfarm.sections.account.advicecentre.models.HeadingRow;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.models.UiModelCta;
import defpackage.isNotAttached;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AdviceCentreViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.advicecentre.AdviceCentreViewModel$setAdviceCentreRows$1", f = "AdviceCentreViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class AdviceCentreViewModel$setAdviceCentreRows$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<RequiredActionEntity> $requiredActions;
    final /* synthetic */ UserEntity $user;
    int label;
    final /* synthetic */ AdviceCentreViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdviceCentreViewModel$setAdviceCentreRows$1(List<RequiredActionEntity> list, AdviceCentreViewModel adviceCentreViewModel, UserEntity userEntity, Continuation<? super AdviceCentreViewModel$setAdviceCentreRows$1> continuation) {
        super(2, continuation);
        this.$requiredActions = list;
        this.this$0 = adviceCentreViewModel;
        this.$user = userEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdviceCentreViewModel$setAdviceCentreRows$1(this.$requiredActions, this.this$0, this.$user, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AdviceCentreViewModel$setAdviceCentreRows$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        MutableLiveData mutableLiveData;
        ContactUsRow contactUsRow;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<RequiredActionEntity> list = this.$requiredActions;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((RequiredActionEntity) it.next()).getResourceId(), RequiredActionEntity.ResourceId.InvestorProfileQuestionnaire.INSTANCE)) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        mutableLiveData = this.this$0.mAdviceCentreRowsLiveData;
        AbsRow[] absRowArr = new AbsRow[2];
        String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12985getAdviceCentreInvestorProfileTitleJxLJQgU(), new MfSParam[0]);
        UserEntity.InvestorProfile investorProfile = this.$user.getInvestorProfile();
        Integer icon = investorProfile != null ? isNotAttached.getIcon(investorProfile) : null;
        UserEntity.InvestorProfile investorProfile2 = this.$user.getInvestorProfile();
        String label = investorProfile2 != null ? isNotAttached.getLabel(investorProfile2) : null;
        UserEntity.InvestorProfile investorProfile3 = this.$user.getInvestorProfile();
        absRowArr[0] = new HeadingRow(m12700smithersCeaDx_A, icon, label, investorProfile3 != null ? isNotAttached.getDescription(investorProfile3) : null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12984getAdviceCentreInvestorProfileSuitableTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12983getAdviceCentreInvestorProfileSuitableDescriptionJxLJQgU(), new MfSParam[0]), z ? new UiModelCta(ButtonSimple.Style.Primary.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12982getAdviceCentreInvestorProfileCtaUpdateJxLJQgU(), new MfSParam[0]), AdviceCentreViewModel.AdviceCentreAction.NavigateToPersonalDetailsUpdate.INSTANCE) : null);
        if (z) {
            contactUsRow = null;
        } else {
            String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12981getAdviceCentreContactUsTitleJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12980getAdviceCentreContactUsDescriptionJxLJQgU(), new MfSParam[0]);
            String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12979getAdviceCentreContactUsCtaJxLJQgU(), new MfSParam[0]);
            final AdviceCentreViewModel adviceCentreViewModel = this.this$0;
            contactUsRow = new ContactUsRow(m12700smithersCeaDx_A2, m12700smithersCeaDx_A3, m12700smithersCeaDx_A4, new Function1() { // from class: com.moneyfarm.sections.account.advicecentre.AdviceCentreViewModel$setAdviceCentreRows$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    Unit invokeSuspend$lambda$2;
                    invokeSuspend$lambda$2 = AdviceCentreViewModel$setAdviceCentreRows$1.invokeSuspend$lambda$2(AdviceCentreViewModel.this, (View) obj2);
                    return invokeSuspend$lambda$2;
                }
            });
        }
        absRowArr[1] = contactUsRow;
        mutableLiveData.setValue(new LiveDataResult.Success(CollectionsKt.listOfNotNull((Object[]) absRowArr)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(AdviceCentreViewModel adviceCentreViewModel, View view) {
        Trackers trackers;
        AppRouter appRouter;
        trackers = adviceCentreViewModel.trackers;
        trackers.trackEvent(new TrackableEvent.AdviceCentreConsultantStarted());
        appRouter = adviceCentreViewModel.appRouter;
        AppRouter.navigateTo$default(appRouter, view.getContext(), new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.AdviceCentre, null, AppRoute.ModalRouteContactUs.CALL_REASON_REVIEW_PROFILE, false, 10, null), false, 4, null);
        return Unit.INSTANCE;
    }
}
