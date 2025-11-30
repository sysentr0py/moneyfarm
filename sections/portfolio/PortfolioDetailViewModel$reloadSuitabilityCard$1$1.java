package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.recommendations.PortfolioRecommendationsSustainabilityEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.PortfolioRecommendationRepository;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.PortfolioDetailViewModel;
import com.moneyfarm.sections.portfolio.common.StatusData;
import com.moneyfarm.sections.portfolio.models.PortfolioNotificationViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioStatusViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import defpackage.isNotAttached;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadSuitabilityCard$1$1", f = "PortfolioDetailViewModel.kt", i = {0}, l = {1032}, m = "invokeSuspend", n = {"notifications"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class PortfolioDetailViewModel$reloadSuitabilityCard$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PortfolioDefinition $portfolio;
    final /* synthetic */ ProductEntity $product;
    Object L$0;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$reloadSuitabilityCard$1$1(PortfolioDetailViewModel portfolioDetailViewModel, PortfolioDefinition portfolioDefinition, ProductEntity productEntity, Continuation<? super PortfolioDetailViewModel$reloadSuitabilityCard$1$1> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
        this.$portfolio = portfolioDefinition;
        this.$product = productEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PortfolioDetailViewModel$reloadSuitabilityCard$1$1(this.this$0, this.$portfolio, this.$product, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PortfolioDetailViewModel$reloadSuitabilityCard$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0363  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableLiveData mutableLiveData;
        List mutableList;
        PortfolioRecommendationRepository portfolioRecommendationRepository;
        Object verifyRecommendationSustainability;
        List list;
        String m15987getPortfolioStatusNotAppropriateDescriptionMarkdownJxLJQgU;
        String message;
        StatusData.Alert alert;
        MutableLiveData mutableLiveData2;
        ViewHolderState viewHolderState;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        PortfolioRecommendationsSustainabilityEntity.Status status;
        String m15984getPortfolioStatusAppropriateTitleJxLJQgU;
        UserEntity userEntity;
        String m12700smithersCeaDx_A;
        List emptyList;
        String str;
        String str2;
        List list2;
        String m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU;
        List listOf;
        String m17281getSustainabilityPreferencesFooterClassicNotInLineJxLJQgU;
        List listOf2;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableLiveData = this.this$0.mPortfolioNotificationLiveData;
            T value = mutableLiveData.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioNotificationViewHolderModel");
            List<PortfolioNotificationViewHolderModel.Notification> notifications = ((PortfolioNotificationViewHolderModel) value).getNotifications();
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : notifications) {
                if (!SetsKt.setOf(PortfolioNotificationViewHolderModel.Notification.Type.UnsuitablePortfolio).contains(((PortfolioNotificationViewHolderModel.Notification) obj3).getType())) {
                    arrayList.add(obj3);
                }
            }
            mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            if (!isNotAttached.isUnsuitable((PortfolioEntity) this.$portfolio)) {
                portfolioRecommendationRepository = this.this$0.portfolioRecommendationRepository;
                this.L$0 = mutableList;
                this.label = 1;
                verifyRecommendationSustainability = portfolioRecommendationRepository.verifyRecommendationSustainability(((PortfolioEntity) this.$portfolio).getRecommendation().getId(), this);
                if (verifyRecommendationSustainability == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = mutableList;
            } else {
                String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16000getPortfolioSuitabilityUnsuitableTitleJxLJQgU(), new MfSParam[0]);
                MfS.Companion companion = MfS.INSTANCE;
                if (this.$product == ProductEntity.SIPPDiscretionaryV2 || this.$product == ProductEntity.SIPPDiscretionaryV2FAD) {
                    m15987getPortfolioStatusNotAppropriateDescriptionMarkdownJxLJQgU = MfSSmithersKey.INSTANCE.m15987getPortfolioStatusNotAppropriateDescriptionMarkdownJxLJQgU();
                } else {
                    m15987getPortfolioStatusNotAppropriateDescriptionMarkdownJxLJQgU = MfSSmithersKey.INSTANCE.m15999getPortfolioSuitabilityUnsuitableTextMarkdownJxLJQgU();
                }
                PortfolioNotificationViewHolderModel.Notification notification = new PortfolioNotificationViewHolderModel.Notification(m12700smithersCeaDx_A2, companion.m12700smithersCeaDx_A(m15987getPortfolioStatusNotAppropriateDescriptionMarkdownJxLJQgU, new MfSParam[0]), AlertStyle.Warning.INSTANCE, PortfolioNotificationViewHolderModel.Notification.Type.UnsuitablePortfolio, PortfolioDetailViewModel.PortfolioDetailAction.NavigateToRecommendationReview.INSTANCE);
                String title = notification.getTitle();
                if ((title == null || title.length() == 0) && ((message = notification.getMessage()) == null || message.length() == 0)) {
                    notification = null;
                }
                if (notification != null) {
                    Boxing.boxBoolean(mutableList.add(notification));
                }
                alert = null;
                mutableLiveData2 = this.this$0.mPortfolioNotificationLiveData;
                viewHolderState = mutableList.isEmpty() ? null : ViewHolderState.READY;
                if (viewHolderState == null) {
                    viewHolderState = ViewHolderState.NOT_READY;
                }
                mutableLiveData2.setValue(new PortfolioNotificationViewHolderModel(mutableList, viewHolderState));
                mutableLiveData3 = this.this$0.mPortfolioStatusLiveData;
                mutableLiveData4 = this.this$0.mPortfolioStatusLiveData;
                T value2 = mutableLiveData4.getValue();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioStatusViewHolderModel");
                PortfolioStatusViewHolderModel portfolioStatusViewHolderModel = (PortfolioStatusViewHolderModel) value2;
                mutableLiveData3.setValue(new PortfolioStatusViewHolderModel(ViewHolderState.READY, StatusData.copy$default(portfolioStatusViewHolderModel.getData(), null, null, alert, 3, null), portfolioStatusViewHolderModel.getShowInfoBottomSheet()));
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.L$0;
            ResultKt.throwOnFailure(obj);
            verifyRecommendationSustainability = obj;
        }
        List list3 = (List) ((Either) verifyRecommendationSustainability).getOrNull();
        if (list3 != null) {
            PortfolioDefinition portfolioDefinition = this.$portfolio;
            Iterator it = list3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                if (Intrinsics.areEqual(((PortfolioRecommendationsSustainabilityEntity) obj2).getModelPortfolioId(), ((PortfolioEntity) portfolioDefinition).getModelPortfolioId())) {
                    break;
                }
            }
            PortfolioRecommendationsSustainabilityEntity portfolioRecommendationsSustainabilityEntity = (PortfolioRecommendationsSustainabilityEntity) obj2;
            if (portfolioRecommendationsSustainabilityEntity != null) {
                status = portfolioRecommendationsSustainabilityEntity.getStatus();
                long timeHorizonYears = ((PortfolioEntity) this.$portfolio).getTimeHorizonYears();
                MfS.Companion companion2 = MfS.INSTANCE;
                if (this.$product != ProductEntity.SIPPDiscretionaryV2 || this.$product == ProductEntity.SIPPDiscretionaryV2FAD) {
                    m15984getPortfolioStatusAppropriateTitleJxLJQgU = MfSSmithersKey.INSTANCE.m15984getPortfolioStatusAppropriateTitleJxLJQgU();
                } else {
                    m15984getPortfolioStatusAppropriateTitleJxLJQgU = MfSSmithersKey.INSTANCE.m15996getPortfolioSuitabilitySuitableTitleJxLJQgU();
                }
                String m12700smithersCeaDx_A3 = companion2.m12700smithersCeaDx_A(m15984getPortfolioStatusAppropriateTitleJxLJQgU, new MfSParam[0]);
                if (this.$product != ProductEntity.SIPPDiscretionaryV2 || this.$product == ProductEntity.SIPPDiscretionaryV2FAD) {
                    MfS.Companion companion3 = MfS.INSTANCE;
                    String m15983getPortfolioStatusAppropriateDescriptionMarkdownJxLJQgU = MfSSmithersKey.INSTANCE.m15983getPortfolioStatusAppropriateDescriptionMarkdownJxLJQgU();
                    MfSParam[] mfSParamArr = new MfSParam[2];
                    MfSParam.Key.Value value3 = MfSParam.Key.Value.INSTANCE;
                    userEntity = this.this$0.mUser;
                    mfSParamArr[0] = new MfSParam(value3, (userEntity == null ? userEntity.getInvestorProfile() : null) == null);
                    mfSParamArr[1] = new MfSParam(MfSParam.Key.RemainingTimeHorizon.INSTANCE, timeHorizonYears);
                    m12700smithersCeaDx_A = companion3.m12700smithersCeaDx_A(m15983getPortfolioStatusAppropriateDescriptionMarkdownJxLJQgU, mfSParamArr);
                    emptyList = CollectionsKt.emptyList();
                    str = null;
                } else {
                    if (status == PortfolioRecommendationsSustainabilityEntity.Status.InLine && ((PortfolioEntity) this.$portfolio).getRecommendation().getInvestmentStyle() == InvestmentStyleEntity.ESG) {
                        m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15992getPortfolioSuitabilitySuitableFooterEsgInLineJxLJQgU(), new MfSParam[0]);
                        m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU = MfSSmithersKey.INSTANCE.m17297getSustainabilityPreferencesListMarkdownInLineJxLJQgU();
                        listOf2 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Boxing.boxBoolean(true), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17289getSustainabilityPreferencesListMarkdownCheck1EsgInLineJxLJQgU())), TuplesKt.to(Boxing.boxBoolean(true), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17292getSustainabilityPreferencesListMarkdownCheck2EsgInLineJxLJQgU())), TuplesKt.to(Boxing.boxBoolean(true), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17295getSustainabilityPreferencesListMarkdownCheck3EsgInLineJxLJQgU()))});
                    } else if (status == PortfolioRecommendationsSustainabilityEntity.Status.NotInLine && ((PortfolioEntity) this.$portfolio).getRecommendation().getInvestmentStyle() == InvestmentStyleEntity.ESG) {
                        m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15993getPortfolioSuitabilitySuitableFooterEsgNotInLineJxLJQgU(), new MfSParam[0]);
                        m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU = MfSSmithersKey.INSTANCE.m17300getSustainabilityPreferencesListMarkdownPartiallyInLineJxLJQgU();
                        listOf2 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Boxing.boxBoolean(true), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17289getSustainabilityPreferencesListMarkdownCheck1EsgInLineJxLJQgU())), TuplesKt.to(Boxing.boxBoolean(true), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17292getSustainabilityPreferencesListMarkdownCheck2EsgInLineJxLJQgU())), TuplesKt.to(Boxing.boxBoolean(false), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17296xc529166c()))});
                    } else {
                        if (status == PortfolioRecommendationsSustainabilityEntity.Status.NotInLine && ((PortfolioEntity) this.$portfolio).getRecommendation().getInvestmentStyle() == InvestmentStyleEntity.Cash) {
                            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15990getPortfolioSuitabilitySuitableFooterCashNotInLineJxLJQgU(), new MfSParam[0]);
                            m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU = MfSSmithersKey.INSTANCE.m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU();
                            listOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Boxing.boxBoolean(false), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17287xa0e0a86e())), TuplesKt.to(Boxing.boxBoolean(false), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17290x2766630d())), TuplesKt.to(Boxing.boxBoolean(false), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17293xadec1dac()))});
                            m17281getSustainabilityPreferencesFooterClassicNotInLineJxLJQgU = MfSSmithersKey.INSTANCE.m17280getSustainabilityPreferencesFooterCashNotInLineJxLJQgU();
                        } else if (status == PortfolioRecommendationsSustainabilityEntity.Status.NotInLine && ((PortfolioEntity) this.$portfolio).getRecommendation().getInvestmentStyle() == InvestmentStyleEntity.Classic) {
                            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15991getPortfolioSuitabilitySuitableFooterClassicNotInLineJxLJQgU(), new MfSParam[0]);
                            m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU = MfSSmithersKey.INSTANCE.m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU();
                            listOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(Boxing.boxBoolean(false), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17288xce6e60f1())), TuplesKt.to(Boxing.boxBoolean(false), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17291x529eadf2())), TuplesKt.to(Boxing.boxBoolean(false), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m17294xd6cefaf3()))});
                            m17281getSustainabilityPreferencesFooterClassicNotInLineJxLJQgU = MfSSmithersKey.INSTANCE.m17281getSustainabilityPreferencesFooterClassicNotInLineJxLJQgU();
                        } else {
                            emptyList = CollectionsKt.emptyList();
                            m12700smithersCeaDx_A = null;
                            str = null;
                        }
                        list2 = listOf;
                        str2 = m17281getSustainabilityPreferencesFooterClassicNotInLineJxLJQgU;
                        str = m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU;
                        StatusData.Alert alert2 = new StatusData.Alert(m12700smithersCeaDx_A3, m12700smithersCeaDx_A, AlertStyle.Positive.INSTANCE, new PortfolioDetailViewModel.PortfolioDetailAction.NavigateToSuitability(this.$portfolio.getName(), m12700smithersCeaDx_A3, Boxing.boxLong(timeHorizonYears), str, list2, str2, null));
                        mutableList = list;
                        alert = alert2;
                        mutableLiveData2 = this.this$0.mPortfolioNotificationLiveData;
                        if (mutableList.isEmpty()) {
                        }
                        if (viewHolderState == null) {
                        }
                        mutableLiveData2.setValue(new PortfolioNotificationViewHolderModel(mutableList, viewHolderState));
                        mutableLiveData3 = this.this$0.mPortfolioStatusLiveData;
                        mutableLiveData4 = this.this$0.mPortfolioStatusLiveData;
                        T value22 = mutableLiveData4.getValue();
                        Intrinsics.checkNotNull(value22, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioStatusViewHolderModel");
                        PortfolioStatusViewHolderModel portfolioStatusViewHolderModel2 = (PortfolioStatusViewHolderModel) value22;
                        mutableLiveData3.setValue(new PortfolioStatusViewHolderModel(ViewHolderState.READY, StatusData.copy$default(portfolioStatusViewHolderModel2.getData(), null, null, alert, 3, null), portfolioStatusViewHolderModel2.getShowInfoBottomSheet()));
                        return Unit.INSTANCE;
                    }
                    str2 = null;
                    list2 = listOf2;
                    str = m17299getSustainabilityPreferencesListMarkdownNotInLineJxLJQgU;
                    StatusData.Alert alert22 = new StatusData.Alert(m12700smithersCeaDx_A3, m12700smithersCeaDx_A, AlertStyle.Positive.INSTANCE, new PortfolioDetailViewModel.PortfolioDetailAction.NavigateToSuitability(this.$portfolio.getName(), m12700smithersCeaDx_A3, Boxing.boxLong(timeHorizonYears), str, list2, str2, null));
                    mutableList = list;
                    alert = alert22;
                    mutableLiveData2 = this.this$0.mPortfolioNotificationLiveData;
                    if (mutableList.isEmpty()) {
                    }
                    if (viewHolderState == null) {
                    }
                    mutableLiveData2.setValue(new PortfolioNotificationViewHolderModel(mutableList, viewHolderState));
                    mutableLiveData3 = this.this$0.mPortfolioStatusLiveData;
                    mutableLiveData4 = this.this$0.mPortfolioStatusLiveData;
                    T value222 = mutableLiveData4.getValue();
                    Intrinsics.checkNotNull(value222, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioStatusViewHolderModel");
                    PortfolioStatusViewHolderModel portfolioStatusViewHolderModel22 = (PortfolioStatusViewHolderModel) value222;
                    mutableLiveData3.setValue(new PortfolioStatusViewHolderModel(ViewHolderState.READY, StatusData.copy$default(portfolioStatusViewHolderModel22.getData(), null, null, alert, 3, null), portfolioStatusViewHolderModel22.getShowInfoBottomSheet()));
                    return Unit.INSTANCE;
                }
                str2 = str;
                list2 = emptyList;
                StatusData.Alert alert222 = new StatusData.Alert(m12700smithersCeaDx_A3, m12700smithersCeaDx_A, AlertStyle.Positive.INSTANCE, new PortfolioDetailViewModel.PortfolioDetailAction.NavigateToSuitability(this.$portfolio.getName(), m12700smithersCeaDx_A3, Boxing.boxLong(timeHorizonYears), str, list2, str2, null));
                mutableList = list;
                alert = alert222;
                mutableLiveData2 = this.this$0.mPortfolioNotificationLiveData;
                if (mutableList.isEmpty()) {
                }
                if (viewHolderState == null) {
                }
                mutableLiveData2.setValue(new PortfolioNotificationViewHolderModel(mutableList, viewHolderState));
                mutableLiveData3 = this.this$0.mPortfolioStatusLiveData;
                mutableLiveData4 = this.this$0.mPortfolioStatusLiveData;
                T value2222 = mutableLiveData4.getValue();
                Intrinsics.checkNotNull(value2222, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioStatusViewHolderModel");
                PortfolioStatusViewHolderModel portfolioStatusViewHolderModel222 = (PortfolioStatusViewHolderModel) value2222;
                mutableLiveData3.setValue(new PortfolioStatusViewHolderModel(ViewHolderState.READY, StatusData.copy$default(portfolioStatusViewHolderModel222.getData(), null, null, alert, 3, null), portfolioStatusViewHolderModel222.getShowInfoBottomSheet()));
                return Unit.INSTANCE;
            }
        }
        status = null;
        long timeHorizonYears2 = ((PortfolioEntity) this.$portfolio).getTimeHorizonYears();
        MfS.Companion companion22 = MfS.INSTANCE;
        if (this.$product != ProductEntity.SIPPDiscretionaryV2) {
        }
        m15984getPortfolioStatusAppropriateTitleJxLJQgU = MfSSmithersKey.INSTANCE.m15984getPortfolioStatusAppropriateTitleJxLJQgU();
        String m12700smithersCeaDx_A32 = companion22.m12700smithersCeaDx_A(m15984getPortfolioStatusAppropriateTitleJxLJQgU, new MfSParam[0]);
        if (this.$product != ProductEntity.SIPPDiscretionaryV2) {
        }
        MfS.Companion companion32 = MfS.INSTANCE;
        String m15983getPortfolioStatusAppropriateDescriptionMarkdownJxLJQgU2 = MfSSmithersKey.INSTANCE.m15983getPortfolioStatusAppropriateDescriptionMarkdownJxLJQgU();
        MfSParam[] mfSParamArr2 = new MfSParam[2];
        MfSParam.Key.Value value32 = MfSParam.Key.Value.INSTANCE;
        userEntity = this.this$0.mUser;
        mfSParamArr2[0] = new MfSParam(value32, (userEntity == null ? userEntity.getInvestorProfile() : null) == null);
        mfSParamArr2[1] = new MfSParam(MfSParam.Key.RemainingTimeHorizon.INSTANCE, timeHorizonYears2);
        m12700smithersCeaDx_A = companion32.m12700smithersCeaDx_A(m15983getPortfolioStatusAppropriateDescriptionMarkdownJxLJQgU2, mfSParamArr2);
        emptyList = CollectionsKt.emptyList();
        str = null;
        str2 = str;
        list2 = emptyList;
        StatusData.Alert alert2222 = new StatusData.Alert(m12700smithersCeaDx_A32, m12700smithersCeaDx_A, AlertStyle.Positive.INSTANCE, new PortfolioDetailViewModel.PortfolioDetailAction.NavigateToSuitability(this.$portfolio.getName(), m12700smithersCeaDx_A32, Boxing.boxLong(timeHorizonYears2), str, list2, str2, null));
        mutableList = list;
        alert = alert2222;
        mutableLiveData2 = this.this$0.mPortfolioNotificationLiveData;
        if (mutableList.isEmpty()) {
        }
        if (viewHolderState == null) {
        }
        mutableLiveData2.setValue(new PortfolioNotificationViewHolderModel(mutableList, viewHolderState));
        mutableLiveData3 = this.this$0.mPortfolioStatusLiveData;
        mutableLiveData4 = this.this$0.mPortfolioStatusLiveData;
        T value22222 = mutableLiveData4.getValue();
        Intrinsics.checkNotNull(value22222, "null cannot be cast to non-null type com.moneyfarm.sections.portfolio.models.PortfolioStatusViewHolderModel");
        PortfolioStatusViewHolderModel portfolioStatusViewHolderModel2222 = (PortfolioStatusViewHolderModel) value22222;
        mutableLiveData3.setValue(new PortfolioStatusViewHolderModel(ViewHolderState.READY, StatusData.copy$default(portfolioStatusViewHolderModel2222.getData(), null, null, alert, 3, null), portfolioStatusViewHolderModel2222.getShowInfoBottomSheet()));
        return Unit.INSTANCE;
    }
}
