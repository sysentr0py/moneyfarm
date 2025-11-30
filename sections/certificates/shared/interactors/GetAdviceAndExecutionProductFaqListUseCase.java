package com.moneyfarm.sections.certificates.shared.interactors;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.FaqList;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetAdviceAndExecutionProductFaqListUseCase.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J1\u0010\f\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0014H\u0007J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0014H\u0007J\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\t0\u00142\u0006\u0010\n\u001a\u00020\u000bH\u0086\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/certificates/shared/interactors/GetAdviceAndExecutionProductFaqListUseCase;", "", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "addFaqReadMoreEntry", "", "", "Lcom/moneyfarm/ui/FaqList$Item;", "productType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;", "addFaqIfNotEmpty", "questionKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "answerKey", "certificateType", "addFaqIfNotEmpty-a2krY6Y", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;)V", "getIncomeProductFaqList", "", "getGrowthProductFaqList", "invoke", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class GetAdviceAndExecutionProductFaqListUseCase {
    public static final int $stable = 0;
    private final Trackers trackers;

    /* compiled from: GetAdviceAndExecutionProductFaqListUseCase.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DetailedInstrumentEntity.InstrumentProductType.values().length];
            try {
                iArr[DetailedInstrumentEntity.InstrumentProductType.INCOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetailedInstrumentEntity.InstrumentProductType.GROWTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public GetAdviceAndExecutionProductFaqListUseCase(Trackers trackers) {
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.trackers = trackers;
    }

    private final void addFaqReadMoreEntry(List<FaqList.Item> list, final DetailedInstrumentEntity.InstrumentProductType instrumentProductType) {
        list.add(new FaqList.Item.ReadMore(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16788getProductSelectionGsFaqsReadMoreJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16789getProductSelectionGsFaqsReadMoreLinkJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.certificates.shared.interactors.GetAdviceAndExecutionProductFaqListUseCase$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit addFaqReadMoreEntry$lambda$0;
                addFaqReadMoreEntry$lambda$0 = GetAdviceAndExecutionProductFaqListUseCase.addFaqReadMoreEntry$lambda$0(GetAdviceAndExecutionProductFaqListUseCase.this, instrumentProductType);
                return addFaqReadMoreEntry$lambda$0;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addFaqReadMoreEntry$lambda$0(GetAdviceAndExecutionProductFaqListUseCase getAdviceAndExecutionProductFaqListUseCase, DetailedInstrumentEntity.InstrumentProductType instrumentProductType) {
        getAdviceAndExecutionProductFaqListUseCase.trackers.trackEvent(new TrackableEvent.AdviceAndExecutionProductDetailsFaqMoreStarted(instrumentProductType));
        return Unit.INSTANCE;
    }

    /* renamed from: addFaqIfNotEmpty-a2krY6Y, reason: not valid java name */
    private final void m18470addFaqIfNotEmptya2krY6Y(List<FaqList.Item> list, String str, String str2, final DetailedInstrumentEntity.InstrumentProductType instrumentProductType) {
        String m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(str, new MfSParam[0]);
        String m4toTextrcJrKQc2 = isNotAttached.m4toTextrcJrKQc(str2, new MfSParam[0]);
        if (m4toTextrcJrKQc.length() <= 0 || m4toTextrcJrKQc2.length() <= 0) {
            return;
        }
        final int size = list.size();
        list.add(new FaqList.Item.Faq(m4toTextrcJrKQc, m4toTextrcJrKQc2, new Function0() { // from class: com.moneyfarm.sections.certificates.shared.interactors.GetAdviceAndExecutionProductFaqListUseCase$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit addFaqIfNotEmpty_a2krY6Y$lambda$1;
                addFaqIfNotEmpty_a2krY6Y$lambda$1 = GetAdviceAndExecutionProductFaqListUseCase.addFaqIfNotEmpty_a2krY6Y$lambda$1(GetAdviceAndExecutionProductFaqListUseCase.this, instrumentProductType, size);
                return addFaqIfNotEmpty_a2krY6Y$lambda$1;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addFaqIfNotEmpty_a2krY6Y$lambda$1(GetAdviceAndExecutionProductFaqListUseCase getAdviceAndExecutionProductFaqListUseCase, DetailedInstrumentEntity.InstrumentProductType instrumentProductType, int i) {
        getAdviceAndExecutionProductFaqListUseCase.trackers.trackEvent(new TrackableEvent.AdviceAndExecutionProductDetailsFaqItemStarted(instrumentProductType, i));
        return Unit.INSTANCE;
    }

    public final List<FaqList.Item> getIncomeProductFaqList() {
        List<FaqList.Item> createListBuilder = CollectionsKt.createListBuilder();
        getIncomeProductFaqList$lambda$2$addFaqIfNotEmpty(this, createListBuilder, MfSSmithersKey.INSTANCE.m16808getProductSelectionGsIncomeFaqsQuestion1JxLJQgU(), MfSSmithersKey.INSTANCE.m16803getProductSelectionGsIncomeFaqsAnswer1JxLJQgU());
        getIncomeProductFaqList$lambda$2$addFaqIfNotEmpty(this, createListBuilder, MfSSmithersKey.INSTANCE.m16809getProductSelectionGsIncomeFaqsQuestion2JxLJQgU(), MfSSmithersKey.INSTANCE.m16804getProductSelectionGsIncomeFaqsAnswer2JxLJQgU());
        getIncomeProductFaqList$lambda$2$addFaqIfNotEmpty(this, createListBuilder, MfSSmithersKey.INSTANCE.m16810getProductSelectionGsIncomeFaqsQuestion3JxLJQgU(), MfSSmithersKey.INSTANCE.m16805getProductSelectionGsIncomeFaqsAnswer3JxLJQgU());
        getIncomeProductFaqList$lambda$2$addFaqIfNotEmpty(this, createListBuilder, MfSSmithersKey.INSTANCE.m16811getProductSelectionGsIncomeFaqsQuestion4JxLJQgU(), MfSSmithersKey.INSTANCE.m16806getProductSelectionGsIncomeFaqsAnswer4JxLJQgU());
        getIncomeProductFaqList$lambda$2$addFaqIfNotEmpty(this, createListBuilder, MfSSmithersKey.INSTANCE.m16812getProductSelectionGsIncomeFaqsQuestion5JxLJQgU(), MfSSmithersKey.INSTANCE.m16807getProductSelectionGsIncomeFaqsAnswer5JxLJQgU());
        addFaqReadMoreEntry(createListBuilder, DetailedInstrumentEntity.InstrumentProductType.INCOME);
        return CollectionsKt.build(createListBuilder);
    }

    private static final void getIncomeProductFaqList$lambda$2$addFaqIfNotEmpty(GetAdviceAndExecutionProductFaqListUseCase getAdviceAndExecutionProductFaqListUseCase, List<FaqList.Item> list, String str, String str2) {
        getAdviceAndExecutionProductFaqListUseCase.m18470addFaqIfNotEmptya2krY6Y(list, str, str2, DetailedInstrumentEntity.InstrumentProductType.INCOME);
    }

    public final List<FaqList.Item> getGrowthProductFaqList() {
        List<FaqList.Item> createListBuilder = CollectionsKt.createListBuilder();
        getGrowthProductFaqList$lambda$4$addFaqIfNotEmpty$3(this, createListBuilder, MfSSmithersKey.INSTANCE.m16796getProductSelectionGsGrowthFaqsQuestion1JxLJQgU(), MfSSmithersKey.INSTANCE.m16791getProductSelectionGsGrowthFaqsAnswer1JxLJQgU());
        getGrowthProductFaqList$lambda$4$addFaqIfNotEmpty$3(this, createListBuilder, MfSSmithersKey.INSTANCE.m16797getProductSelectionGsGrowthFaqsQuestion2JxLJQgU(), MfSSmithersKey.INSTANCE.m16792getProductSelectionGsGrowthFaqsAnswer2JxLJQgU());
        getGrowthProductFaqList$lambda$4$addFaqIfNotEmpty$3(this, createListBuilder, MfSSmithersKey.INSTANCE.m16798getProductSelectionGsGrowthFaqsQuestion3JxLJQgU(), MfSSmithersKey.INSTANCE.m16793getProductSelectionGsGrowthFaqsAnswer3JxLJQgU());
        getGrowthProductFaqList$lambda$4$addFaqIfNotEmpty$3(this, createListBuilder, MfSSmithersKey.INSTANCE.m16799getProductSelectionGsGrowthFaqsQuestion4JxLJQgU(), MfSSmithersKey.INSTANCE.m16794getProductSelectionGsGrowthFaqsAnswer4JxLJQgU());
        getGrowthProductFaqList$lambda$4$addFaqIfNotEmpty$3(this, createListBuilder, MfSSmithersKey.INSTANCE.m16800getProductSelectionGsGrowthFaqsQuestion5JxLJQgU(), MfSSmithersKey.INSTANCE.m16795getProductSelectionGsGrowthFaqsAnswer5JxLJQgU());
        addFaqReadMoreEntry(createListBuilder, DetailedInstrumentEntity.InstrumentProductType.GROWTH);
        return CollectionsKt.build(createListBuilder);
    }

    private static final void getGrowthProductFaqList$lambda$4$addFaqIfNotEmpty$3(GetAdviceAndExecutionProductFaqListUseCase getAdviceAndExecutionProductFaqListUseCase, List<FaqList.Item> list, String str, String str2) {
        getAdviceAndExecutionProductFaqListUseCase.m18470addFaqIfNotEmptya2krY6Y(list, str, str2, DetailedInstrumentEntity.InstrumentProductType.GROWTH);
    }

    public final List<FaqList.Item> invoke(DetailedInstrumentEntity.InstrumentProductType productType) {
        Intrinsics.checkNotNullParameter(productType, "productType");
        int i = WhenMappings.$EnumSwitchMapping$0[productType.ordinal()];
        if (i == 1) {
            return getIncomeProductFaqList();
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return getGrowthProductFaqList();
    }
}
