package com.moneyfarm.ui.mappers;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ComponentsMapper.kt */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a\u0010\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006*\u00020\b\"\u0015\u0010\t\u001a\u00020\n*\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"showInfoSheet", "Lcom/moneyfarm/ui/BottomSheetContent;", "Landroid/content/Context;", "markdown", "", "toComponentsBreakdown", "", "Lcom/moneyfarm/ui/portfolio/PortfolioComponentsBreakdownView$ItemUI;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine;", "labelKey", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;", "getLabelKey", "(Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;)Ljava/lang/String;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ComponentsMapperKt {
    private static final BottomSheetContent showInfoSheet(Context context, String str) {
        FragmentManager supportFragmentManager;
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity == null || (supportFragmentManager = parentFragmentActivity.getSupportFragmentManager()) == null) {
            return null;
        }
        BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(null).setText(str);
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(supportFragmentManager), text, null, 2, null);
        return BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16373getProductIntroFaqsAnswerModalCtaJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.ui.mappers.ComponentsMapperKt$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    public static final List<PortfolioComponentsBreakdownView.ItemUI> toComponentsBreakdown(LifeInsuranceLine lifeInsuranceLine) {
        String m16243x10ed8319;
        final String m16244x875dc228;
        String m12700smithersCeaDx_A;
        Intrinsics.checkNotNullParameter(lifeInsuranceLine, "<this>");
        PortfolioComponentsBreakdownView.ItemUI[] itemUIArr = new PortfolioComponentsBreakdownView.ItemUI[2];
        if (lifeInsuranceLine instanceof LifeInsuranceLine.FirstBranch) {
            m16243x10ed8319 = MfSSmithersKey.INSTANCE.m16227xdfa3bbd0();
            m16244x875dc228 = MfSSmithersKey.INSTANCE.m16228x354753df();
        } else {
            if (!(lifeInsuranceLine instanceof LifeInsuranceLine.MultiBranch)) {
                throw new NoWhenBranchMatchedException();
            }
            m16243x10ed8319 = MfSSmithersKey.INSTANCE.m16243x10ed8319();
            m16244x875dc228 = MfSSmithersKey.INSTANCE.m16244x875dc228();
        }
        itemUIArr[0] = new PortfolioComponentsBreakdownView.ItemUI("cnp", lifeInsuranceLine.getCnpManagedWeight(), isNotAttached.m4toTextrcJrKQc(m16243x10ed8319, new MfSParam[0]), new Function1() { // from class: com.moneyfarm.ui.mappers.ComponentsMapperKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit componentsBreakdown$lambda$5$lambda$4;
                componentsBreakdown$lambda$5$lambda$4 = ComponentsMapperKt.toComponentsBreakdown$lambda$5$lambda$4(m16244x875dc228, (Context) obj);
                return componentsBreakdown$lambda$5$lambda$4;
            }
        }, R.color.ChartStackedPrimary, (List) null, 32, (DefaultConstructorMarker) null);
        float unitLinkedWeight = lifeInsuranceLine.getUnitLinkedWeight();
        if (Intrinsics.areEqual(lifeInsuranceLine, LifeInsuranceLine.FirstBranch.INSTANCE)) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16229xc8cf8544(), new MfSParam[0]);
        } else {
            if (!(lifeInsuranceLine instanceof LifeInsuranceLine.MultiBranch)) {
                throw new NoWhenBranchMatchedException();
            }
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16245xcec49e4d(), new MfSParam(MfSParam.Key.Value.INSTANCE, ((LifeInsuranceLine.MultiBranch) lifeInsuranceLine).getUnitLinkedLineName()));
        }
        itemUIArr[1] = new PortfolioComponentsBreakdownView.ItemUI("unit-linked", unitLinkedWeight, m12700smithersCeaDx_A, new Function1() { // from class: com.moneyfarm.ui.mappers.ComponentsMapperKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit componentsBreakdown$lambda$6;
                componentsBreakdown$lambda$6 = ComponentsMapperKt.toComponentsBreakdown$lambda$6((Context) obj);
                return componentsBreakdown$lambda$6;
            }
        }, R.color.ChartStackedSecondary, (List) null, 32, (DefaultConstructorMarker) null);
        return CollectionsKt.listOf((Object[]) itemUIArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toComponentsBreakdown$lambda$5$lambda$4(String str, Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        showInfoSheet(it, isNotAttached.m4toTextrcJrKQc(str, new MfSParam[0]));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toComponentsBreakdown$lambda$6(Context it) {
        Intrinsics.checkNotNullParameter(it, "it");
        showInfoSheet(it, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16207x9af69ec9(), new MfSParam[0]));
        return Unit.INSTANCE;
    }

    public static final String getLabelKey(LifeInsuranceLine.MultiBranch multiBranch) {
        Intrinsics.checkNotNullParameter(multiBranch, "<this>");
        if (Intrinsics.areEqual(multiBranch, LifeInsuranceLine.MultiBranch.LineA.INSTANCE)) {
            return MfSSmithersKey.INSTANCE.m16248x32dfad64();
        }
        if (Intrinsics.areEqual(multiBranch, LifeInsuranceLine.MultiBranch.LineB.INSTANCE)) {
            return MfSSmithersKey.INSTANCE.m16249x14bd7703();
        }
        if (Intrinsics.areEqual(multiBranch, LifeInsuranceLine.MultiBranch.LineC.INSTANCE)) {
            return MfSSmithersKey.INSTANCE.m16250xf69b40a2();
        }
        if (Intrinsics.areEqual(multiBranch, LifeInsuranceLine.MultiBranch.LineD.INSTANCE)) {
            return MfSSmithersKey.INSTANCE.m16251xd8790a41();
        }
        if (Intrinsics.areEqual(multiBranch, LifeInsuranceLine.MultiBranch.LineE.INSTANCE)) {
            return MfSSmithersKey.INSTANCE.m16252xba56d3e0();
        }
        throw new NoWhenBranchMatchedException();
    }
}
