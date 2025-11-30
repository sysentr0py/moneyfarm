package com.moneyfarm.sections.dashboard;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.router.AppRoute;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DashboardViewModelCommon.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/DashboardViewModelCommon;", "", "<init>", "()V", "getShareInvestingStoriesAction", "Lcom/moneyfarm/router/AppRoute$ModalRouteShareInvestingStories$Action;", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "accounts", "", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DashboardViewModelCommon {
    public static final int $stable = 0;
    public static final DashboardViewModelCommon INSTANCE = new DashboardViewModelCommon();

    /* compiled from: DashboardViewModelCommon.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PlatformEntity.values().length];
            try {
                iArr[PlatformEntity.IT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlatformEntity.GB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private DashboardViewModelCommon() {
    }

    public final AppRoute.ModalRouteShareInvestingStories.Action getShareInvestingStoriesAction(UserEntity user, List<AccountEntity> accounts) {
        boolean z;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        ArrayList arrayList = new ArrayList();
        for (Object obj : accounts) {
            if (((AccountEntity) obj).getProduct().getInvestmentStrategy() == InvestmentStrategyEntity.XO) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        int i = WhenMappings.$EnumSwitchMapping$0[user.getPlatform().ordinal()];
        boolean z2 = true;
        if (i == 1) {
            if (arrayList2.isEmpty()) {
                return AppRoute.ModalRouteShareInvestingStories.Action.ShareInvestingIntroIt;
            }
            return null;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        ArrayList arrayList3 = arrayList2;
        boolean z3 = arrayList3 instanceof Collection;
        if (!z3 || !arrayList3.isEmpty()) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                if (((AccountEntity) it.next()).getProduct().getInvestmentType() == PortfolioTypeEntity.GIA) {
                    z = true;
                    break;
                }
            }
        }
        z = false;
        if (!z3 || !arrayList3.isEmpty()) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                if (((AccountEntity) it2.next()).getProduct().getInvestmentType() == PortfolioTypeEntity.ISA) {
                    break;
                }
            }
        }
        z2 = false;
        if (z && z2) {
            return null;
        }
        if (z2) {
            return AppRoute.ModalRouteShareInvestingStories.Action.GiaIntro;
        }
        if (z) {
            return AppRoute.ModalRouteShareInvestingStories.Action.IsaIntro;
        }
        return AppRoute.ModalRouteShareInvestingStories.Action.ShareInvestingIntroUk;
    }
}
