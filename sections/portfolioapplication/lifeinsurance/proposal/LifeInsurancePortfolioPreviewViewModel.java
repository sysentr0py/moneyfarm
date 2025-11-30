package com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal;

import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.domain.stories.AdvantagesMFM;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroLifeInsurance;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroStories;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel;
import com.moneyfarm.ui.StoryCardsSlider;
import com.moneyfarm.ui.TagView;
import com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking;
import com.moneyfarm.ui.carousel.tracking.StoryCarouselTracking;
import com.moneyfarm.ui.mappers.ComponentsMapperKt;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import com.moneyfarm.utils.MfTimeUtil;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import defpackage.isNotAttached;
import defpackage.read;
import io.sentry.protocol.Request;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.ResponseBody;

/* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 (2\u00020\u0001:\u0004%&'(B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001aJ\u0006\u0010 \u001a\u00020\u001cJ\u0006\u0010!\u001a\u00020\u001cJ\u0018\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00128F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014R\u0016\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "arguments", "Landroid/os/Bundle;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Landroid/app/Application;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "lifeInsuranceRepository", "Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Landroid/os/Bundle;Landroid/app/Application;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "sideEffectChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$SideEffect;", "sideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "getSideEffectFlow", "()Lkotlinx/coroutines/flow/Flow;", "uiModelFlow", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel;", "getUiModelFlow", "lifeInsuranceEntityFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "updateLifeInsuranceEntity", "", "entity", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "", "acceptProposal", "downloadProposal", "buildListItems", "", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem;", "UiModel", "AdvantagesStoriesTracker", "SideEffect", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsurancePortfolioPreviewViewModel extends AbsLifeInsuranceStepViewModel {
    private final Application application;
    private final Datamanager datamanager;
    private final MutableStateFlow<LifeInsuranceEntity> lifeInsuranceEntityFlow;
    private final String lifeInsuranceId;
    private final LifeInsuranceRepository lifeInsuranceRepository;
    private final Channel<SideEffect> sideEffectChannel;
    private final Trackers trackers;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public LifeInsurancePortfolioPreviewViewModel(Bundle bundle, Application application, Datamanager datamanager, LifeInsuranceRepository lifeInsuranceRepository, Trackers trackers) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(lifeInsuranceRepository, "lifeInsuranceRepository");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.application = application;
        this.datamanager = datamanager;
        this.lifeInsuranceRepository = lifeInsuranceRepository;
        this.trackers = trackers;
        this.sideEffectChannel = ChannelKt.Channel$default(-2, null, null, 6, null);
        this.lifeInsuranceEntityFlow = StateFlowKt.MutableStateFlow(null);
        String string = bundle != null ? bundle.getString(LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID) : null;
        if (string != null) {
            this.lifeInsuranceId = string;
            return;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public final Flow<SideEffect> getSideEffectFlow() {
        return FlowKt.receiveAsFlow(this.sideEffectChannel);
    }

    public final Flow<UiModel> getUiModelFlow() {
        final MutableStateFlow<LifeInsuranceEntity> mutableStateFlow = this.lifeInsuranceEntityFlow;
        return new Flow<UiModel>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ LifeInsurancePortfolioPreviewViewModel this$0;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel$special$$inlined$map$1$2", f = "LifeInsurancePortfolioPreviewViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                /* loaded from: classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, LifeInsurancePortfolioPreviewViewModel lifeInsurancePortfolioPreviewViewModel) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = lifeInsurancePortfolioPreviewViewModel;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    int i;
                    List buildListItems;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            i = anonymousClass1.label;
                            if (i != 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                LifeInsuranceEntity lifeInsuranceEntity = (LifeInsuranceEntity) obj;
                                Integer daysLeft = lifeInsuranceEntity != null ? LifeInsurancePortfolioPreviewViewModel.INSTANCE.getDaysLeft(lifeInsuranceEntity) : null;
                                buildListItems = this.this$0.buildListItems(lifeInsuranceEntity);
                                LifeInsurancePortfolioPreviewViewModel.UiModel uiModel = new LifeInsurancePortfolioPreviewViewModel.UiModel(daysLeft, buildListItems);
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(uiModel, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i2 = anonymousClass1.I$0;
                                Object obj3 = anonymousClass1.L$2;
                                Object obj4 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    anonymousClass1 = new AnonymousClass1(continuation);
                    Object obj22 = anonymousClass1.result;
                    Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = anonymousClass1.label;
                    if (i != 0) {
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super LifeInsurancePortfolioPreviewViewModel.UiModel> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector, this), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        };
    }

    public final void updateLifeInsuranceEntity(LifeInsuranceEntity entity) {
        this.lifeInsuranceEntityFlow.tryEmit(entity);
    }

    public final void acceptProposal() {
        updateLifeInsuranceWith(new LifeInsurancePortfolioPreviewViewModel$acceptProposal$1(this, null));
    }

    public final void downloadProposal() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LifeInsurancePortfolioPreviewViewModel$downloadProposal$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<UiModel.ListItem> buildListItems(LifeInsuranceEntity entity) {
        LifeInsuranceEntity.Proposal proposal;
        String portfolioModelId;
        LifeInsuranceLine fromModelPortfolioId;
        String m14246x40e6f396;
        List createListBuilder = CollectionsKt.createListBuilder();
        if (entity != null && (proposal = entity.getProposal()) != null && (portfolioModelId = proposal.getPortfolioModelId()) != null && (fromModelPortfolioId = DomainmodelExtensionsKt.fromModelPortfolioId(LifeInsuranceLine.INSTANCE, portfolioModelId)) != null) {
            LifeInsuranceEntity.Proposal proposal2 = entity.getProposal();
            Double contributionOneOffAmount = proposal2 != null ? proposal2.getContributionOneOffAmount() : null;
            if (contributionOneOffAmount != null) {
                createListBuilder.add(new UiModel.ListItem.LineOverview(fromModelPortfolioId, contributionOneOffAmount.doubleValue()));
            }
            LifeInsuranceEntity.Proposal proposal3 = entity.getProposal();
            if (proposal3 != null && proposal3.getInvestmentLineDocumentId() != null) {
                createListBuilder.add(UiModel.ListItem.RecommendationDownload.INSTANCE);
            }
            createListBuilder.add(UiModel.ListItem.SectionTitle.m20563boximpl(UiModel.ListItem.SectionTitle.m20564constructorimpl(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14961getPortfolioAssetAllocationTitleJxLJQgU(), new MfSParam[0]))));
            createListBuilder.add(UiModel.ListItem.Composition.m20549boximpl(UiModel.ListItem.Composition.m20550constructorimpl(ComponentsMapperKt.toComponentsBreakdown(fromModelPortfolioId))));
            createListBuilder.add(UiModel.ListItem.SectionTitle.m20563boximpl(UiModel.ListItem.SectionTitle.m20564constructorimpl(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14237x26e2b243(), new MfSParam[0]))));
            if (Intrinsics.areEqual(fromModelPortfolioId, LifeInsuranceLine.FirstBranch.INSTANCE)) {
                m14246x40e6f396 = MfSSmithersKey.INSTANCE.m14243x8007c18d();
            } else {
                if (!(fromModelPortfolioId instanceof LifeInsuranceLine.MultiBranch)) {
                    throw new NoWhenBranchMatchedException();
                }
                m14246x40e6f396 = MfSSmithersKey.INSTANCE.m14246x40e6f396();
            }
            createListBuilder.add(UiModel.ListItem.Details.m20556boximpl(UiModel.ListItem.Details.m20557constructorimpl(new UiModel.ListItem.Details.Entry[]{new UiModel.ListItem.Details.Entry(null, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14235xc30cc872(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(m14246x40e6f396, new MfSParam[0])), new UiModel.ListItem.Details.Entry(new UiModel.ListItem.Details.Entry.Tag(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16008getPortfolioTagManagedJxLJQgU(), new MfSParam[0]), TagView.Style.Neutral.INSTANCE), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14238xa202989b(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15737getPortfolioInvestmentAllocationManagedMarkdownJxLJQgU(), new MfSParam[0])), new UiModel.ListItem.Details.Entry(new UiModel.ListItem.Details.Entry.Tag(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16003getPortfolioTagClassicJxLJQgU(), new MfSParam[0]), TagView.Style.Neutral.INSTANCE), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14239xebcdf549(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15741getPortfolioInvestmentFocusClassicMarkdownJxLJQgU(), new MfSParam[0]))})));
            String m14236x6e479751 = MfSSmithersKey.INSTANCE.m14236x6e479751();
            MfSParam[] markdownPlaceholders = INSTANCE.getMarkdownPlaceholders(entity);
            createListBuilder.add(new UiModel.ListItem.Footer(isNotAttached.m4toTextrcJrKQc(m14236x6e479751, (MfSParam[]) Arrays.copyOf(markdownPlaceholders, markdownPlaceholders.length)), new Function1() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    boolean buildListItems$lambda$6$lambda$3;
                    buildListItems$lambda$6$lambda$3 = LifeInsurancePortfolioPreviewViewModel.buildListItems$lambda$6$lambda$3(LifeInsurancePortfolioPreviewViewModel.this, (String) obj);
                    return Boolean.valueOf(buildListItems$lambda$6$lambda$3);
                }
            }));
            createListBuilder.add(UiModel.ListItem.SectionTitle.m20563boximpl(UiModel.ListItem.SectionTitle.m20564constructorimpl(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16726getProductIntroSliderLabelManagedPortfoliosLifeInsuranceJxLJQgU(), new MfSParam[0]))));
            createListBuilder.add(new UiModel.ListItem.Stories(ProductIntroLifeInsurance.STORY_ID, ProductIntroStories.INSTANCE.lifeInsurance(), new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    IStoryCarouselTracking buildListItems$lambda$6$lambda$4;
                    buildListItems$lambda$6$lambda$4 = LifeInsurancePortfolioPreviewViewModel.buildListItems$lambda$6$lambda$4(LifeInsurancePortfolioPreviewViewModel.this);
                    return buildListItems$lambda$6$lambda$4;
                }
            }));
            createListBuilder.add(UiModel.ListItem.SectionTitle.m20563boximpl(UiModel.ListItem.SectionTitle.m20564constructorimpl(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m17776getWizardComponentPortfolioPreviewAdvantagesMfTitleJxLJQgU(), new MfSParam[0]))));
            createListBuilder.add(new UiModel.ListItem.Stories("portfolio-preview", AdvantagesMFM.INSTANCE.getStory(this.datamanager.getPlatformEntity()), new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    IStoryCarouselTracking buildListItems$lambda$6$lambda$5;
                    buildListItems$lambda$6$lambda$5 = LifeInsurancePortfolioPreviewViewModel.buildListItems$lambda$6$lambda$5(LifeInsurancePortfolioPreviewViewModel.this);
                    return buildListItems$lambda$6$lambda$5;
                }
            }));
            createListBuilder.add(UiModel.ListItem.SectionTitle.m20563boximpl(UiModel.ListItem.SectionTitle.m20564constructorimpl(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m17929getWizardComponentPortfolioPreviewSupportTitleJxLJQgU(), new MfSParam[0]))));
            createListBuilder.add(UiModel.ListItem.ContactUs.INSTANCE);
        }
        return CollectionsKt.build(createListBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean buildListItems$lambda$6$lambda$3(LifeInsurancePortfolioPreviewViewModel lifeInsurancePortfolioPreviewViewModel, String str) {
        if (str == null) {
            return false;
        }
        lifeInsurancePortfolioPreviewViewModel.sideEffectChannel.mo9388trySendJP2dKIU(SideEffect.OpenPdfLink.m20542boximpl(SideEffect.OpenPdfLink.m20543constructorimpl(Uri.parse(str))));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IStoryCarouselTracking buildListItems$lambda$6$lambda$4(LifeInsurancePortfolioPreviewViewModel lifeInsurancePortfolioPreviewViewModel) {
        return new StoryCarouselTracking(lifeInsurancePortfolioPreviewViewModel.trackers);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IStoryCarouselTracking buildListItems$lambda$6$lambda$5(LifeInsurancePortfolioPreviewViewModel lifeInsurancePortfolioPreviewViewModel) {
        return new AdvantagesStoriesTracker(lifeInsurancePortfolioPreviewViewModel.trackers);
    }

    /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J*\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel;", "", "daysLeft", "", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem;", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "getDaysLeft", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getEntries", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "", "ListItem", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UiModel {
        public static final int $stable = 8;
        private final Integer daysLeft;
        private final List<ListItem> entries;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UiModel copy$default(UiModel uiModel, Integer num, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                num = uiModel.daysLeft;
            }
            if ((i & 2) != 0) {
                list = uiModel.entries;
            }
            return uiModel.copy(num, list);
        }

        /* renamed from: component1, reason: from getter */
        public final Integer getDaysLeft() {
            return this.daysLeft;
        }

        public final List<ListItem> component2() {
            return this.entries;
        }

        public final UiModel copy(Integer daysLeft, List<? extends ListItem> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            return new UiModel(daysLeft, entries);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiModel)) {
                return false;
            }
            UiModel uiModel = (UiModel) other;
            return Intrinsics.areEqual(this.daysLeft, uiModel.daysLeft) && Intrinsics.areEqual(this.entries, uiModel.entries);
        }

        public int hashCode() {
            Integer num = this.daysLeft;
            return ((num == null ? 0 : num.hashCode()) * 31) + this.entries.hashCode();
        }

        public String toString() {
            return "UiModel(daysLeft=" + this.daysLeft + ", entries=" + this.entries + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public UiModel(Integer num, List<? extends ListItem> entries) {
            Intrinsics.checkNotNullParameter(entries, "entries");
            this.daysLeft = num;
            this.entries = entries;
        }

        public final Integer getDaysLeft() {
            return this.daysLeft;
        }

        public final List<ListItem> getEntries() {
            return this.entries;
        }

        /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\u0082\u0001\b\n\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem;", "", "SectionTitle", "LineOverview", "RecommendationDownload", "Composition", "Stories", "ContactUs", "Details", "Footer", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Composition;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$ContactUs;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Footer;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$LineOverview;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$RecommendationDownload;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$SectionTitle;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Stories;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface ListItem {

            /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$SectionTitle;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem;", "title", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @JvmInline
            /* loaded from: classes10.dex */
            public static final class SectionTitle implements ListItem {
                private final String title;

                /* renamed from: box-impl, reason: not valid java name */
                public static final /* synthetic */ SectionTitle m20563boximpl(String str) {
                    return new SectionTitle(str);
                }

                /* renamed from: constructor-impl, reason: not valid java name */
                public static String m20564constructorimpl(String title) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    return title;
                }

                /* renamed from: equals-impl, reason: not valid java name */
                public static boolean m20565equalsimpl(String str, Object obj) {
                    return (obj instanceof SectionTitle) && Intrinsics.areEqual(str, ((SectionTitle) obj).m20569unboximpl());
                }

                /* renamed from: equals-impl0, reason: not valid java name */
                public static final boolean m20566equalsimpl0(String str, String str2) {
                    return Intrinsics.areEqual(str, str2);
                }

                /* renamed from: hashCode-impl, reason: not valid java name */
                public static int m20567hashCodeimpl(String str) {
                    return str.hashCode();
                }

                /* renamed from: toString-impl, reason: not valid java name */
                public static String m20568toStringimpl(String str) {
                    return "SectionTitle(title=" + str + ")";
                }

                public boolean equals(Object obj) {
                    return m20565equalsimpl(this.title, obj);
                }

                public int hashCode() {
                    return m20567hashCodeimpl(this.title);
                }

                public String toString() {
                    return m20568toStringimpl(this.title);
                }

                /* renamed from: unbox-impl, reason: not valid java name */
                public final /* synthetic */ String m20569unboximpl() {
                    return this.title;
                }

                private /* synthetic */ SectionTitle(String str) {
                    this.title = str;
                }

                public final String getTitle() {
                    return this.title;
                }
            }

            /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$LineOverview;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem;", "line", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine;", "initialContribution", "", "<init>", "(Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine;D)V", "getLine", "()Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine;", "getInitialContribution", "()D", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class LineOverview implements ListItem {
                public static final int $stable = 8;
                private final double initialContribution;
                private final LifeInsuranceLine line;

                public static /* synthetic */ LineOverview copy$default(LineOverview lineOverview, LifeInsuranceLine lifeInsuranceLine, double d, int i, Object obj) {
                    if ((i & 1) != 0) {
                        lifeInsuranceLine = lineOverview.line;
                    }
                    if ((i & 2) != 0) {
                        d = lineOverview.initialContribution;
                    }
                    return lineOverview.copy(lifeInsuranceLine, d);
                }

                /* renamed from: component1, reason: from getter */
                public final LifeInsuranceLine getLine() {
                    return this.line;
                }

                /* renamed from: component2, reason: from getter */
                public final double getInitialContribution() {
                    return this.initialContribution;
                }

                public final LineOverview copy(LifeInsuranceLine line, double initialContribution) {
                    Intrinsics.checkNotNullParameter(line, "line");
                    return new LineOverview(line, initialContribution);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof LineOverview)) {
                        return false;
                    }
                    LineOverview lineOverview = (LineOverview) other;
                    return Intrinsics.areEqual(this.line, lineOverview.line) && Double.compare(this.initialContribution, lineOverview.initialContribution) == 0;
                }

                public int hashCode() {
                    return (this.line.hashCode() * 31) + Double.hashCode(this.initialContribution);
                }

                public String toString() {
                    return "LineOverview(line=" + this.line + ", initialContribution=" + this.initialContribution + ")";
                }

                public LineOverview(LifeInsuranceLine line, double d) {
                    Intrinsics.checkNotNullParameter(line, "line");
                    this.line = line;
                    this.initialContribution = d;
                }

                public final double getInitialContribution() {
                    return this.initialContribution;
                }

                public final LifeInsuranceLine getLine() {
                    return this.line;
                }
            }

            /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$RecommendationDownload;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class RecommendationDownload implements ListItem {
                public static final int $stable = 0;
                public static final RecommendationDownload INSTANCE = new RecommendationDownload();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof RecommendationDownload)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return -1622917826;
                }

                public String toString() {
                    return "RecommendationDownload";
                }

                private RecommendationDownload() {
                }
            }

            /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0088\u0001\u0002¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Composition;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem;", "items", "", "Lcom/moneyfarm/ui/portfolio/PortfolioComponentsBreakdownView$ItemUI;", "constructor-impl", "(Ljava/util/List;)Ljava/util/List;", "getItems", "()Ljava/util/List;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/util/List;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/util/List;)I", "toString", "", "toString-impl", "(Ljava/util/List;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @JvmInline
            /* loaded from: classes10.dex */
            public static final class Composition implements ListItem {
                private final List<PortfolioComponentsBreakdownView.ItemUI> items;

                /* renamed from: box-impl, reason: not valid java name */
                public static final /* synthetic */ Composition m20549boximpl(List list) {
                    return new Composition(list);
                }

                /* renamed from: constructor-impl, reason: not valid java name */
                public static List<? extends PortfolioComponentsBreakdownView.ItemUI> m20550constructorimpl(List<PortfolioComponentsBreakdownView.ItemUI> items) {
                    Intrinsics.checkNotNullParameter(items, "items");
                    return items;
                }

                /* renamed from: equals-impl, reason: not valid java name */
                public static boolean m20551equalsimpl(List<? extends PortfolioComponentsBreakdownView.ItemUI> list, Object obj) {
                    return (obj instanceof Composition) && Intrinsics.areEqual(list, ((Composition) obj).getItems());
                }

                /* renamed from: equals-impl0, reason: not valid java name */
                public static final boolean m20552equalsimpl0(List<? extends PortfolioComponentsBreakdownView.ItemUI> list, List<? extends PortfolioComponentsBreakdownView.ItemUI> list2) {
                    return Intrinsics.areEqual(list, list2);
                }

                /* renamed from: hashCode-impl, reason: not valid java name */
                public static int m20553hashCodeimpl(List<? extends PortfolioComponentsBreakdownView.ItemUI> list) {
                    return list.hashCode();
                }

                /* renamed from: toString-impl, reason: not valid java name */
                public static String m20554toStringimpl(List<? extends PortfolioComponentsBreakdownView.ItemUI> list) {
                    return "Composition(items=" + list + ")";
                }

                public boolean equals(Object obj) {
                    return m20551equalsimpl(this.items, obj);
                }

                public int hashCode() {
                    return m20553hashCodeimpl(this.items);
                }

                public String toString() {
                    return m20554toStringimpl(this.items);
                }

                /* renamed from: unbox-impl, reason: not valid java name and from getter */
                public final /* synthetic */ List getItems() {
                    return this.items;
                }

                private /* synthetic */ Composition(List list) {
                    this.items = list;
                }

                public final List<PortfolioComponentsBreakdownView.ItemUI> getItems() {
                    return this.items;
                }
            }

            /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
            @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bHÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Stories;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem;", "storyId", "", "storyCardItems", "", "Lcom/moneyfarm/ui/StoryCardsSlider$StoryCardItem;", "getCustomTracker", "Lkotlin/Function0;", "Lcom/moneyfarm/ui/carousel/tracking/IStoryCarouselTracking;", "<init>", "(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "getStoryId", "()Ljava/lang/String;", "getStoryCardItems", "()Ljava/util/List;", "getGetCustomTracker", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class Stories implements ListItem {
                public static final int $stable = 8;
                private final Function0<IStoryCarouselTracking> getCustomTracker;
                private final List<StoryCardsSlider.StoryCardItem> storyCardItems;
                private final String storyId;

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Stories copy$default(Stories stories, String str, List list, Function0 function0, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = stories.storyId;
                    }
                    if ((i & 2) != 0) {
                        list = stories.storyCardItems;
                    }
                    if ((i & 4) != 0) {
                        function0 = stories.getCustomTracker;
                    }
                    return stories.copy(str, list, function0);
                }

                /* renamed from: component1, reason: from getter */
                public final String getStoryId() {
                    return this.storyId;
                }

                public final List<StoryCardsSlider.StoryCardItem> component2() {
                    return this.storyCardItems;
                }

                public final Function0<IStoryCarouselTracking> component3() {
                    return this.getCustomTracker;
                }

                public final Stories copy(String storyId, List<StoryCardsSlider.StoryCardItem> storyCardItems, Function0<? extends IStoryCarouselTracking> getCustomTracker) {
                    Intrinsics.checkNotNullParameter(storyCardItems, "storyCardItems");
                    Intrinsics.checkNotNullParameter(getCustomTracker, "getCustomTracker");
                    return new Stories(storyId, storyCardItems, getCustomTracker);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Stories)) {
                        return false;
                    }
                    Stories stories = (Stories) other;
                    return Intrinsics.areEqual(this.storyId, stories.storyId) && Intrinsics.areEqual(this.storyCardItems, stories.storyCardItems) && Intrinsics.areEqual(this.getCustomTracker, stories.getCustomTracker);
                }

                public int hashCode() {
                    String str = this.storyId;
                    return ((((str == null ? 0 : str.hashCode()) * 31) + this.storyCardItems.hashCode()) * 31) + this.getCustomTracker.hashCode();
                }

                public String toString() {
                    return "Stories(storyId=" + this.storyId + ", storyCardItems=" + this.storyCardItems + ", getCustomTracker=" + this.getCustomTracker + ")";
                }

                /* JADX WARN: Multi-variable type inference failed */
                public Stories(String str, List<StoryCardsSlider.StoryCardItem> storyCardItems, Function0<? extends IStoryCarouselTracking> getCustomTracker) {
                    Intrinsics.checkNotNullParameter(storyCardItems, "storyCardItems");
                    Intrinsics.checkNotNullParameter(getCustomTracker, "getCustomTracker");
                    this.storyId = str;
                    this.storyCardItems = storyCardItems;
                    this.getCustomTracker = getCustomTracker;
                }

                public /* synthetic */ Stories(String str, List list, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? null : str, list, function0);
                }

                public final Function0<IStoryCarouselTracking> getGetCustomTracker() {
                    return this.getCustomTracker;
                }

                public final List<StoryCardsSlider.StoryCardItem> getStoryCardItems() {
                    return this.storyCardItems;
                }

                public final String getStoryId() {
                    return this.storyId;
                }
            }

            /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$ContactUs;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class ContactUs implements ListItem {
                public static final int $stable = 0;
                public static final ContactUs INSTANCE = new ContactUs();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ContactUs)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return 27216353;
                }

                public String toString() {
                    return "ContactUs";
                }

                private ContactUs() {
                }
            }

            /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
            @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u00002\u00020\u0001:\u0001\u0018B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b\u0088\u0001\u0002¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details$Entry;", "constructor-impl", "([Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details$Entry;)[Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details$Entry;", "getEntries", "()[Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details$Entry;", "[Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details$Entry;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "([Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details$Entry;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "([Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details$Entry;)I", "toString", "", "toString-impl", "([Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details$Entry;)Ljava/lang/String;", "Entry", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @JvmInline
            /* loaded from: classes10.dex */
            public static final class Details implements ListItem {
                private final Entry[] entries;

                /* renamed from: box-impl, reason: not valid java name */
                public static final /* synthetic */ Details m20556boximpl(Entry[] entryArr) {
                    return new Details(entryArr);
                }

                /* renamed from: constructor-impl, reason: not valid java name */
                public static Entry[] m20557constructorimpl(Entry[] entries) {
                    Intrinsics.checkNotNullParameter(entries, "entries");
                    return entries;
                }

                /* renamed from: equals-impl, reason: not valid java name */
                public static boolean m20558equalsimpl(Entry[] entryArr, Object obj) {
                    return (obj instanceof Details) && Intrinsics.areEqual(entryArr, ((Details) obj).m20562unboximpl());
                }

                /* renamed from: equals-impl0, reason: not valid java name */
                public static final boolean m20559equalsimpl0(Entry[] entryArr, Entry[] entryArr2) {
                    return Intrinsics.areEqual(entryArr, entryArr2);
                }

                /* renamed from: hashCode-impl, reason: not valid java name */
                public static int m20560hashCodeimpl(Entry[] entryArr) {
                    return Arrays.hashCode(entryArr);
                }

                /* renamed from: toString-impl, reason: not valid java name */
                public static String m20561toStringimpl(Entry[] entryArr) {
                    return "Details(entries=" + Arrays.toString(entryArr) + ")";
                }

                public boolean equals(Object obj) {
                    return m20558equalsimpl(this.entries, obj);
                }

                public int hashCode() {
                    return m20560hashCodeimpl(this.entries);
                }

                public String toString() {
                    return m20561toStringimpl(this.entries);
                }

                /* renamed from: unbox-impl, reason: not valid java name */
                public final /* synthetic */ Entry[] m20562unboximpl() {
                    return this.entries;
                }

                private /* synthetic */ Details(Entry[] entryArr) {
                    this.entries = entryArr;
                }

                public final Entry[] getEntries() {
                    return this.entries;
                }

                /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
                @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B#\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details$Entry;", "", "tag", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details$Entry$Tag;", "title", "", "description", "<init>", "(Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details$Entry$Tag;Ljava/lang/String;Ljava/lang/String;)V", "getTag", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details$Entry$Tag;", "getTitle", "()Ljava/lang/String;", "getDescription", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "Tag", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes10.dex */
                public static final /* data */ class Entry {
                    public static final int $stable = 0;
                    private final String description;
                    private final Tag tag;
                    private final String title;

                    public static /* synthetic */ Entry copy$default(Entry entry, Tag tag, String str, String str2, int i, Object obj) {
                        if ((i & 1) != 0) {
                            tag = entry.tag;
                        }
                        if ((i & 2) != 0) {
                            str = entry.title;
                        }
                        if ((i & 4) != 0) {
                            str2 = entry.description;
                        }
                        return entry.copy(tag, str, str2);
                    }

                    /* renamed from: component1, reason: from getter */
                    public final Tag getTag() {
                        return this.tag;
                    }

                    /* renamed from: component2, reason: from getter */
                    public final String getTitle() {
                        return this.title;
                    }

                    /* renamed from: component3, reason: from getter */
                    public final String getDescription() {
                        return this.description;
                    }

                    public final Entry copy(Tag tag, String title, String description) {
                        Intrinsics.checkNotNullParameter(title, "title");
                        Intrinsics.checkNotNullParameter(description, "description");
                        return new Entry(tag, title, description);
                    }

                    public boolean equals(Object other) {
                        if (this == other) {
                            return true;
                        }
                        if (!(other instanceof Entry)) {
                            return false;
                        }
                        Entry entry = (Entry) other;
                        return Intrinsics.areEqual(this.tag, entry.tag) && Intrinsics.areEqual(this.title, entry.title) && Intrinsics.areEqual(this.description, entry.description);
                    }

                    public int hashCode() {
                        Tag tag = this.tag;
                        return ((((tag == null ? 0 : tag.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode();
                    }

                    public String toString() {
                        return "Entry(tag=" + this.tag + ", title=" + this.title + ", description=" + this.description + ")";
                    }

                    public Entry(Tag tag, String title, String description) {
                        Intrinsics.checkNotNullParameter(title, "title");
                        Intrinsics.checkNotNullParameter(description, "description");
                        this.tag = tag;
                        this.title = title;
                        this.description = description;
                    }

                    public /* synthetic */ Entry(Tag tag, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                        this((i & 1) != 0 ? null : tag, str, str2);
                    }

                    public final String getDescription() {
                        return this.description;
                    }

                    public final Tag getTag() {
                        return this.tag;
                    }

                    public final String getTitle() {
                        return this.title;
                    }

                    /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
                    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Details$Entry$Tag;", "", "label", "", "style", "Lcom/moneyfarm/ui/TagView$Style;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ui/TagView$Style;)V", "getLabel", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/ui/TagView$Style;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                    /* loaded from: classes10.dex */
                    public static final /* data */ class Tag {
                        public static final int $stable = 0;
                        private final String label;
                        private final TagView.Style style;

                        public static /* synthetic */ Tag copy$default(Tag tag, String str, TagView.Style style, int i, Object obj) {
                            if ((i & 1) != 0) {
                                str = tag.label;
                            }
                            if ((i & 2) != 0) {
                                style = tag.style;
                            }
                            return tag.copy(str, style);
                        }

                        /* renamed from: component1, reason: from getter */
                        public final String getLabel() {
                            return this.label;
                        }

                        /* renamed from: component2, reason: from getter */
                        public final TagView.Style getStyle() {
                            return this.style;
                        }

                        public final Tag copy(String label, TagView.Style style) {
                            Intrinsics.checkNotNullParameter(label, "label");
                            Intrinsics.checkNotNullParameter(style, "style");
                            return new Tag(label, style);
                        }

                        public boolean equals(Object other) {
                            if (this == other) {
                                return true;
                            }
                            if (!(other instanceof Tag)) {
                                return false;
                            }
                            Tag tag = (Tag) other;
                            return Intrinsics.areEqual(this.label, tag.label) && Intrinsics.areEqual(this.style, tag.style);
                        }

                        public int hashCode() {
                            return (this.label.hashCode() * 31) + this.style.hashCode();
                        }

                        public String toString() {
                            return "Tag(label=" + this.label + ", style=" + this.style + ")";
                        }

                        public Tag(String label, TagView.Style style) {
                            Intrinsics.checkNotNullParameter(label, "label");
                            Intrinsics.checkNotNullParameter(style, "style");
                            this.label = label;
                            this.style = style;
                        }

                        public final String getLabel() {
                            return this.label;
                        }

                        public final TagView.Style getStyle() {
                            return this.style;
                        }
                    }
                }
            }

            /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
            @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B6\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012%\u0010\u0004\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J(\u0010\u0011\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005HÆ\u0003J<\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032'\b\u0002\u0010\u0004\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR0\u0010\u0004\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0003¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem$Footer;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$UiModel$ListItem;", "markdown", "", "customLinkHandler", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getMarkdown", "()Ljava/lang/String;", "getCustomLinkHandler", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class Footer implements ListItem {
                public static final int $stable = 0;
                private final Function1<String, Boolean> customLinkHandler;
                private final String markdown;

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Footer copy$default(Footer footer, String str, Function1 function1, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = footer.markdown;
                    }
                    if ((i & 2) != 0) {
                        function1 = footer.customLinkHandler;
                    }
                    return footer.copy(str, function1);
                }

                /* renamed from: component1, reason: from getter */
                public final String getMarkdown() {
                    return this.markdown;
                }

                public final Function1<String, Boolean> component2() {
                    return this.customLinkHandler;
                }

                public final Footer copy(String markdown, Function1<? super String, Boolean> customLinkHandler) {
                    Intrinsics.checkNotNullParameter(markdown, "markdown");
                    return new Footer(markdown, customLinkHandler);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Footer)) {
                        return false;
                    }
                    Footer footer = (Footer) other;
                    return Intrinsics.areEqual(this.markdown, footer.markdown) && Intrinsics.areEqual(this.customLinkHandler, footer.customLinkHandler);
                }

                public int hashCode() {
                    int hashCode = this.markdown.hashCode() * 31;
                    Function1<String, Boolean> function1 = this.customLinkHandler;
                    return hashCode + (function1 == null ? 0 : function1.hashCode());
                }

                public String toString() {
                    return "Footer(markdown=" + this.markdown + ", customLinkHandler=" + this.customLinkHandler + ")";
                }

                /* JADX WARN: Multi-variable type inference failed */
                public Footer(String markdown, Function1<? super String, Boolean> function1) {
                    Intrinsics.checkNotNullParameter(markdown, "markdown");
                    this.markdown = markdown;
                    this.customLinkHandler = function1;
                }

                public final Function1<String, Boolean> getCustomLinkHandler() {
                    return this.customLinkHandler;
                }

                public final String getMarkdown() {
                    return this.markdown;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$AdvantagesStoriesTracker;", "Lcom/moneyfarm/ui/carousel/tracking/StoryCarouselTracking;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "onTrackingStoryChange", "", "storyId", "", AnalyticsPropertyKeys.STEP, "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class AdvantagesStoriesTracker extends StoryCarouselTracking {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdvantagesStoriesTracker(Trackers trackers) {
            super(trackers);
            Intrinsics.checkNotNullParameter(trackers, "trackers");
        }

        @Override // com.moneyfarm.ui.carousel.tracking.StoryCarouselTracking, com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking
        public void onTrackingStoryChange(String storyId, int step) {
            Intrinsics.checkNotNullParameter(storyId, "storyId");
            super.onTrackingStoryChange(storyId, step);
            getTrackers().trackEvent(new TrackableEvent.WizardEventStoryViewed(TrackableEvent.WizardEventStoryViewed.Story.PortfolioPreviewWhyMoneyfarm, step));
        }
    }

    /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$SideEffect;", "", "FileDownloaded", "OpenPdfLink", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$SideEffect$FileDownloaded;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$SideEffect$OpenPdfLink;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface SideEffect {

        /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$SideEffect$FileDownloaded;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$SideEffect;", "uri", "Landroid/net/Uri;", "constructor-impl", "(Landroid/net/Uri;)Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Landroid/net/Uri;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Landroid/net/Uri;)I", "toString", "", "toString-impl", "(Landroid/net/Uri;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes10.dex */
        public static final class FileDownloaded implements SideEffect {
            private final Uri uri;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ FileDownloaded m20535boximpl(Uri uri) {
                return new FileDownloaded(uri);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static Uri m20536constructorimpl(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                return uri;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m20537equalsimpl(Uri uri, Object obj) {
                return (obj instanceof FileDownloaded) && Intrinsics.areEqual(uri, ((FileDownloaded) obj).m20541unboximpl());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m20538equalsimpl0(Uri uri, Uri uri2) {
                return Intrinsics.areEqual(uri, uri2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m20539hashCodeimpl(Uri uri) {
                return uri.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m20540toStringimpl(Uri uri) {
                return "FileDownloaded(uri=" + uri + ")";
            }

            public boolean equals(Object obj) {
                return m20537equalsimpl(this.uri, obj);
            }

            public int hashCode() {
                return m20539hashCodeimpl(this.uri);
            }

            public String toString() {
                return m20540toStringimpl(this.uri);
            }

            /* renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ Uri m20541unboximpl() {
                return this.uri;
            }

            private /* synthetic */ FileDownloaded(Uri uri) {
                this.uri = uri;
            }

            public final Uri getUri() {
                return this.uri;
            }
        }

        /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$SideEffect$OpenPdfLink;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$SideEffect;", "uri", "Landroid/net/Uri;", "constructor-impl", "(Landroid/net/Uri;)Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Landroid/net/Uri;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Landroid/net/Uri;)I", "toString", "", "toString-impl", "(Landroid/net/Uri;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        @JvmInline
        /* loaded from: classes10.dex */
        public static final class OpenPdfLink implements SideEffect {
            private final Uri uri;

            /* renamed from: box-impl, reason: not valid java name */
            public static final /* synthetic */ OpenPdfLink m20542boximpl(Uri uri) {
                return new OpenPdfLink(uri);
            }

            /* renamed from: constructor-impl, reason: not valid java name */
            public static Uri m20543constructorimpl(Uri uri) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                return uri;
            }

            /* renamed from: equals-impl, reason: not valid java name */
            public static boolean m20544equalsimpl(Uri uri, Object obj) {
                return (obj instanceof OpenPdfLink) && Intrinsics.areEqual(uri, ((OpenPdfLink) obj).m20548unboximpl());
            }

            /* renamed from: equals-impl0, reason: not valid java name */
            public static final boolean m20545equalsimpl0(Uri uri, Uri uri2) {
                return Intrinsics.areEqual(uri, uri2);
            }

            /* renamed from: hashCode-impl, reason: not valid java name */
            public static int m20546hashCodeimpl(Uri uri) {
                return uri.hashCode();
            }

            /* renamed from: toString-impl, reason: not valid java name */
            public static String m20547toStringimpl(Uri uri) {
                return "OpenPdfLink(uri=" + uri + ")";
            }

            public boolean equals(Object obj) {
                return m20544equalsimpl(this.uri, obj);
            }

            public int hashCode() {
                return m20546hashCodeimpl(this.uri);
            }

            public String toString() {
                return m20547toStringimpl(this.uri);
            }

            /* renamed from: unbox-impl, reason: not valid java name */
            public final /* synthetic */ Uri m20548unboximpl() {
                return this.uri;
            }

            private /* synthetic */ OpenPdfLink(Uri uri) {
                this.uri = uri;
            }

            public final Uri getUri() {
                return this.uri;
            }
        }
    }

    /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0082@¢\u0006\u0002\u0010\tR\u0017\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010*\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/proposal/LifeInsurancePortfolioPreviewViewModel$Companion;", "", "<init>", "()V", "getDocumentFileResponse", "Lokhttp3/ResponseBody;", "Lcom/moneyfarm/core/Datamanager;", "id", "", "(Lcom/moneyfarm/core/Datamanager;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "daysLeft", "", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "getDaysLeft", "(Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;)Ljava/lang/Integer;", "markdownPlaceholders", "", "Lcom/moneyfarm/i18n/MfSParam;", "getMarkdownPlaceholders", "(Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;)[Lcom/moneyfarm/i18n/MfSParam;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: LifeInsurancePortfolioPreviewViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LifeInsuranceEntity.Proposal.PolicyType.values().length];
                try {
                    iArr[LifeInsuranceEntity.Proposal.PolicyType.FirstBranch.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LifeInsuranceEntity.Proposal.PolicyType.MultiBranch.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Integer getDaysLeft(LifeInsuranceEntity lifeInsuranceEntity) {
            String expirationDate;
            Date parseDate;
            Intrinsics.checkNotNullParameter(lifeInsuranceEntity, "<this>");
            LifeInsuranceEntity.Application application = lifeInsuranceEntity.getApplication();
            if (application == null || (expirationDate = application.getExpirationDate()) == null || (parseDate = read.parseDate(expirationDate)) == null) {
                return null;
            }
            return Integer.valueOf(MfTimeUtil.INSTANCE.getDaysFromExpiration(parseDate));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final MfSParam[] getMarkdownPlaceholders(LifeInsuranceEntity lifeInsuranceEntity) {
            String str;
            String str2;
            LifeInsuranceEntity.Proposal proposal = lifeInsuranceEntity.getProposal();
            LifeInsuranceEntity.Proposal.PolicyType policyType = proposal != null ? proposal.getPolicyType() : null;
            int i = policyType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[policyType.ordinal()];
            if (i == -1) {
                str = "";
                str2 = "";
            } else if (i == 1) {
                str = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14259getLifeInsuranceOnboardingPageProposalFirstBranchKidLinkJxLJQgU(), new MfSParam[0]);
                str2 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14258xa8b65974(), new MfSParam[0]);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                str = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14263getLifeInsuranceOnboardingPageProposalMultiBranchKidLinkJxLJQgU(), new MfSParam[0]);
                str2 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14262x1109f7fd(), new MfSParam[0]);
            }
            return new MfSParam[]{new MfSParam(MfSParam.Key.Kid.INSTANCE, str), new MfSParam(MfSParam.Key.InformativeSet.INSTANCE, str2)};
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Object getDocumentFileResponse(Datamanager datamanager, String str, Continuation<? super ResponseBody> continuation) {
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
            cancellableContinuationImpl.initCancellability();
            final CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
            datamanager.getDocumentFileById(null, str, new MfClientManager.MFCallback<ResponseBody>() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.proposal.LifeInsurancePortfolioPreviewViewModel$Companion$getDocumentFileResponse$2$1
                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onResponse(ResponseBody response) {
                    CancellableContinuation<ResponseBody> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m22924constructorimpl(response));
                }

                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onFailure(MfError error) {
                    CancellableContinuation<ResponseBody> cancellableContinuation = cancellableContinuationImpl2;
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m22924constructorimpl(null));
                }
            });
            Object result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuation);
            }
            return result;
        }
    }
}
