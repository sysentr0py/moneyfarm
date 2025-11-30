package com.moneyfarm.sections.wizard.components.portfolioPreview;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.p002enum.InvestmentStyle;
import com.moneyfarm.data.p002enum.PortfolioRisk;
import com.moneyfarm.databinding.ScreenPortfolioPreviewSwitcherBinding;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPortfolioPreview;
import com.moneyfarm.ui.segment.SegmentView;
import com.moneyfarm.ui.segment.uimodels.UISegmentItem;
import io.sentry.Session;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioPreviewSwitcher.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJZ\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e28\u0010\u000f\u001a4\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00050\u0010JT\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000e28\u0010\u000f\u001a4\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u000b\u0012\u0015\u0012\u0013\u0018\u00010\u000e¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00050\u0010H\u0002¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/portfolioPreview/PortfolioPreviewSwitcher;", "", "<init>", "()V", Session.JsonKeys.INIT, "", "binding", "Lcom/moneyfarm/databinding/ScreenPortfolioPreviewSwitcherBinding;", "innerStickyTabHolder", "Landroid/view/View;", "setup", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview;", "selectedState", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPortfolioPreview$PortfolioPreviewState;", "onSelect", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "portfolioPreviewState", "select", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioPreviewSwitcher {
    public static final int $stable = 0;

    /* compiled from: PortfolioPreviewSwitcher.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[InvestmentStyle.values().length];
            try {
                iArr[InvestmentStyle.Cash.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PortfolioRisk.values().length];
            try {
                iArr2[PortfolioRisk.Low.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[PortfolioRisk.Medium.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PortfolioRisk.High.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[InvestmentAllocationEntity.values().length];
            try {
                iArr3[InvestmentAllocationEntity.Fixed.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[InvestmentAllocationEntity.Managed.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[InvestmentAllocationEntity.ManagedComponents.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[InvestmentAllocationEntity.Undefined.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public final void init(final ScreenPortfolioPreviewSwitcherBinding binding, final View innerStickyTabHolder) {
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(innerStickyTabHolder, "innerStickyTabHolder");
        binding.stickySwitcher.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewSwitcher$$ExternalSyntheticLambda1
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                PortfolioPreviewSwitcher.init$lambda$0(innerStickyTabHolder, binding, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(View view, ScreenPortfolioPreviewSwitcherBinding screenPortfolioPreviewSwitcherBinding, View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        view.setMinimumHeight(screenPortfolioPreviewSwitcherBinding.stickySwitcher.getMeasuredHeight());
    }

    public final void setup(ScreenPortfolioPreviewSwitcherBinding binding, final VMPortfolioPreview component, VMPortfolioPreview.PortfolioPreviewState selectedState, final Function2<? super VMPortfolioPreview, ? super VMPortfolioPreview.PortfolioPreviewState, Unit> onSelect) {
        String m12700smithersCeaDx_A;
        String m17941getWizardComponentPortfolioPreviewSwitcherLowerJxLJQgU;
        List list;
        String m12700smithersCeaDx_A2;
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        int i = 1;
        if (WhenMappings.$EnumSwitchMapping$0[component.getInvestmentStyle().ordinal()] == 1) {
            LinearLayout root = binding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            LinearLayout linearLayout = root;
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = 0;
                linearLayout.setLayoutParams(layoutParams);
                select(component, selectedState, onSelect);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        LinearLayout root2 = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        LinearLayout linearLayout2 = root2;
        ViewGroup.LayoutParams layoutParams2 = linearLayout2.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = -2;
            linearLayout2.setLayoutParams(layoutParams2);
            int i2 = 3;
            int i3 = 2;
            final List listOfNotNull = CollectionsKt.listOfNotNull((Object[]) new VMPortfolioPreview.PortfolioPreviewState[]{component.getPortfolioPreviewStateRiskLow(), component.getPortfolioPreviewStateRiskMedium(), component.getPortfolioPreviewStateRiskHigh()});
            PortfolioRisk[] portfolioRiskArr = new PortfolioRisk[3];
            portfolioRiskArr[0] = component.getPortfolioPreviewStateRiskLow() != null ? PortfolioRisk.Low : null;
            portfolioRiskArr[1] = component.getPortfolioPreviewStateRiskMedium() != null ? PortfolioRisk.Medium : null;
            portfolioRiskArr[2] = component.getPortfolioPreviewStateRiskHigh() != null ? PortfolioRisk.High : null;
            List listOfNotNull2 = CollectionsKt.listOfNotNull((Object[]) portfolioRiskArr);
            SegmentView segmentView = binding.stickySwitcherSegmentView;
            List list2 = listOfNotNull2;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            int i4 = 0;
            for (Object obj : list2) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                MfS.Companion companion = MfS.INSTANCE;
                int i6 = WhenMappings.$EnumSwitchMapping$1[((PortfolioRisk) obj).ordinal()];
                if (i6 == i) {
                    m17941getWizardComponentPortfolioPreviewSwitcherLowerJxLJQgU = MfSSmithersKey.INSTANCE.m17941getWizardComponentPortfolioPreviewSwitcherLowerJxLJQgU();
                } else if (i6 == i3) {
                    m17941getWizardComponentPortfolioPreviewSwitcherLowerJxLJQgU = MfSSmithersKey.INSTANCE.m17944getWizardComponentPortfolioPreviewSwitcherRecommendedJxLJQgU();
                } else {
                    if (i6 != i2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    m17941getWizardComponentPortfolioPreviewSwitcherLowerJxLJQgU = MfSSmithersKey.INSTANCE.m17940getWizardComponentPortfolioPreviewSwitcherHigherJxLJQgU();
                }
                String m12700smithersCeaDx_A3 = companion.m12700smithersCeaDx_A(m17941getWizardComponentPortfolioPreviewSwitcherLowerJxLJQgU, new MfSParam[0]);
                int i7 = WhenMappings.$EnumSwitchMapping$2[component.getInvestmentAllocation().ordinal()];
                if (i7 == i) {
                    list = listOfNotNull2;
                    m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17939getWizardComponentPortfolioPreviewSwitcherFixedLabelJxLJQgU(), new MfSParam(MfSParam.Key.Level.INSTANCE, ((VMPortfolioPreview.PortfolioPreviewState) listOfNotNull.get(i4)).getRisk()));
                } else if (i7 == 2) {
                    list = listOfNotNull2;
                    m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17942getWizardComponentPortfolioPreviewSwitcherManagedLabelJxLJQgU(), new MfSParam(MfSParam.Key.Level.INSTANCE, ((VMPortfolioPreview.PortfolioPreviewState) listOfNotNull.get(i4)).getRisk()));
                } else if (i7 == 3) {
                    list = listOfNotNull2;
                    m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17942getWizardComponentPortfolioPreviewSwitcherManagedLabelJxLJQgU(), new MfSParam(MfSParam.Key.Level.INSTANCE, ((VMPortfolioPreview.PortfolioPreviewState) listOfNotNull.get(i4)).getRisk()));
                } else {
                    if (i7 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MfS.Companion companion2 = MfS.INSTANCE;
                    String m17942getWizardComponentPortfolioPreviewSwitcherManagedLabelJxLJQgU = MfSSmithersKey.INSTANCE.m17942getWizardComponentPortfolioPreviewSwitcherManagedLabelJxLJQgU();
                    MfSParam[] mfSParamArr = new MfSParam[i];
                    list = listOfNotNull2;
                    mfSParamArr[0] = new MfSParam(MfSParam.Key.Level.INSTANCE, ((VMPortfolioPreview.PortfolioPreviewState) listOfNotNull.get(i4)).getRisk());
                    m12700smithersCeaDx_A2 = companion2.m12700smithersCeaDx_A(m17942getWizardComponentPortfolioPreviewSwitcherManagedLabelJxLJQgU, mfSParamArr);
                }
                arrayList.add(new UISegmentItem(m12700smithersCeaDx_A3, m12700smithersCeaDx_A2, i4, 0, 0, 24, null));
                i4 = i5;
                listOfNotNull2 = list;
                i2 = 3;
                i = 1;
                i3 = 2;
            }
            segmentView.setSegmentItems(arrayList);
            segmentView.setEnableAnimation(true);
            segmentView.setAnimationDuration(200L);
            segmentView.setSelectedIndexValue(CollectionsKt.indexOf((List<? extends VMPortfolioPreview.PortfolioPreviewState>) listOfNotNull, selectedState));
            segmentView.setActionOnClick(new Function2() { // from class: com.moneyfarm.sections.wizard.components.portfolioPreview.PortfolioPreviewSwitcher$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    Unit unit;
                    unit = PortfolioPreviewSwitcher.setup$lambda$8$lambda$7(PortfolioPreviewSwitcher.this, component, listOfNotNull, onSelect, ((Integer) obj2).intValue(), (UISegmentItem) obj3);
                    return unit;
                }
            });
            TextView textView = binding.stickySwitcherHeading;
            if (listOfNotNull2.size() == 1) {
                textView.setClickable(false);
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17945getWizardComponentPortfolioPreviewSwitcherSingleHeadingJxLJQgU(), new MfSParam[0]);
            } else {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17943getWizardComponentPortfolioPreviewSwitcherMultiHeadingJxLJQgU(), new MfSParam[0]);
            }
            textView.setText(m12700smithersCeaDx_A);
            select(component, selectedState, onSelect);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setup$lambda$8$lambda$7(PortfolioPreviewSwitcher portfolioPreviewSwitcher, VMPortfolioPreview vMPortfolioPreview, List list, Function2 function2, int i, UISegmentItem uISegmentItem) {
        Intrinsics.checkNotNullParameter(uISegmentItem, "<unused var>");
        portfolioPreviewSwitcher.select(vMPortfolioPreview, (VMPortfolioPreview.PortfolioPreviewState) list.get(i), function2);
        return Unit.INSTANCE;
    }

    private final void select(VMPortfolioPreview component, VMPortfolioPreview.PortfolioPreviewState portfolioPreviewState, Function2<? super VMPortfolioPreview, ? super VMPortfolioPreview.PortfolioPreviewState, Unit> onSelect) {
        onSelect.invoke(component, portfolioPreviewState);
    }
}
