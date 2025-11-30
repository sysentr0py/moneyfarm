package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import com.moneyfarm.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceNavUtils.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsuranceNavUtils;", "", "<init>", "()V", "popEntireBackStack", "", "builder", "Landroidx/navigation/NavOptionsBuilder;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceNavUtils {
    public static final int $stable = 0;
    public static final LifeInsuranceNavUtils INSTANCE = new LifeInsuranceNavUtils();

    private LifeInsuranceNavUtils() {
    }

    public final void popEntireBackStack(NavOptionsBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.popUpTo(R.id.life_insurance_application_flow, new Function1() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceNavUtils$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit popEntireBackStack$lambda$0;
                popEntireBackStack$lambda$0 = LifeInsuranceNavUtils.popEntireBackStack$lambda$0((PopUpToBuilder) obj);
                return popEntireBackStack$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit popEntireBackStack$lambda$0(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(true);
        return Unit.INSTANCE;
    }
}
