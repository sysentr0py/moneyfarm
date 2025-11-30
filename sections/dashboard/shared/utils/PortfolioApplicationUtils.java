package com.moneyfarm.sections.dashboard.shared.utils;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardBreadcrumb;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.PortfolioConstraintAmountRange;
import com.moneyfarm.domain.entities.PortfolioConstraintCreation;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.payment.InvestmentOrdersEntity;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.entities.payment.PaymentOrderEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioProductType;
import com.moneyfarm.domain.entities.portfolio.PortfolioPromotionInterestsEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.portfolio.XoPortfolioEntity;
import com.moneyfarm.domain.entities.product.InvestmentAllocationEntity;
import com.moneyfarm.domain.entities.product.InvestmentStyleEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioApplicationRow;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioRow;
import com.moneyfarm.sections.dashboard.shared.models.UiModelLinkSimpleCta;
import com.moneyfarm.sections.dashboard.shared.models.UiModelNotification;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.TagView;
import com.moneyfarm.ui.models.UiModelCta;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import defpackage.getReadableAddress;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PortfolioApplicationUtils.kt */
@Metadata(d1 = {"\u0000¸\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jj\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aJ8\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00110$J\u0085\u0004\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u00052\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u00010\u00052\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u0006\u0010:\u001a\u00020;2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\f2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\f2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\f2\u0018\u0010B\u001a\u0014\u0012\u0004\u0012\u00020D\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0E0C2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\f2\b\u0010I\u001a\u0004\u0018\u00010J2\b\u0010K\u001a\u0004\u0018\u00010!2\u0014\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00132!\u0010M\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020\u00110\u000f2!\u0010Q\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020\u00110\u000f26\u0010R\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(P\u0012\u0013\u0012\u00110H¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(T\u0012\u0004\u0012\u00020\u00110S28\u0010U\u001a4\u0012\u0013\u0012\u00110(¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b('\u0012\u0015\u0012\u0013\u0018\u00010V¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(W\u0012\u0004\u0012\u00020\u00110S2:\u0010X\u001a6\u0012\u0013\u0012\u00110(¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b('\u0012\u0015\u0012\u0013\u0018\u00010V¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(W\u0012\u0004\u0012\u00020\u0011\u0018\u00010S¢\u0006\u0002\u0010YJ9\u0010Z\u001a\u00020\u00052\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020\u00102\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010^JB\u0010_\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020a\u0012\u0004\u0012\u0002060`0\f2\b\u0010[\u001a\u0004\u0018\u00010\\2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0002J6\u0010b\u001a\b\u0012\u0004\u0012\u00020c0\f2\b\u0010[\u001a\u0004\u0018\u00010\\2\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u0002042\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00050\fH\u0002JÌ\u0002\u0010d\u001a\b\u0012\u0004\u0012\u00020e0\f2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u00052\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u0010:\u001a\u00020;2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\f2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\f2\b\u0010W\u001a\u0004\u0018\u00010V2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\f2\u0018\u0010B\u001a\u0014\u0012\u0004\u0012\u00020D\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0E0C2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\f2!\u0010M\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020\u00110\u000f2!\u0010Q\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020\u00110\u000f26\u0010R\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(P\u0012\u0013\u0012\u00110H¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(T\u0012\u0004\u0012\u00020\u00110S2:\u0010X\u001a6\u0012\u0013\u0012\u00110(¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b('\u0012\u0015\u0012\u0013\u0018\u00010V¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(W\u0012\u0004\u0012\u00020\u0011\u0018\u00010SJ\u0095\u0001\u0010f\u001a\b\u0012\u0004\u0012\u00020e0\f2\u0006\u0010:\u001a\u00020;2\u0006\u0010'\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\f\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\f2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\f2\u0018\u0010B\u001a\u0014\u0012\u0004\u0012\u00020D\u0012\n\u0012\b\u0012\u0004\u0012\u00020F0E0C2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\f2!\u0010M\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020\u00110\u000fH\u0002J\"\u0010g\u001a\u0004\u0018\u00010e2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\f2\b\u0010)\u001a\u0004\u0018\u00010\u0005H\u0002JX\u0010h\u001a\u0004\u0018\u00010e2\u0006\u0010'\u001a\u00020(2\b\u0010W\u001a\u0004\u0018\u00010V2:\u0010i\u001a6\u0012\u0013\u0012\u00110(¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b('\u0012\u0015\u0012\u0013\u0018\u00010V¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(W\u0012\u0004\u0012\u00020\u0011\u0018\u00010SH\u0002JX\u0010j\u001a\u0004\u0018\u00010e2\u0006\u0010P\u001a\u00020\u00052\f\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\f26\u0010R\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(P\u0012\u0013\u0012\u00110H¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(T\u0012\u0004\u0012\u00020\u00110SH\u0002J5\u0010k\u001a\u0004\u0018\u00010e2\u0006\u0010'\u001a\u00020(2!\u0010Q\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020\u00110\u000fH\u0002J\f\u0010l\u001a\u00020m*\u00020(H\u0002J\u001a\u0010n\u001a\u00020\u0010*\u00020(2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\fH\u0002JP\u0010o\u001a\u0004\u0018\u00010e2\u0006\u0010'\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020F0E2!\u0010M\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020\u00110\u000fH\u0002¢\u0006\u0002\u0010qJl\u0010r\u001a\u0004\u0018\u00010e2\u0006\u0010'\u001a\u00020(2\u0006\u0010-\u001a\u00020.2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020F0E2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\f2\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\f2!\u0010M\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(P\u0012\u0004\u0012\u00020\u00110\u000fH\u0002¢\u0006\u0002\u0010sJb\u0010t\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010u\u001a\u00020v2\u0006\u0010w\u001a\u00020\u001026\u0010x\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(y\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(z\u0012\u0004\u0012\u00020\u00110S2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00110$J\u0089\u0001\u0010|\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010}\u001a\u00020~2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u007f0\f2\u0007\u0010\u0080\u0001\u001a\u00020\u000526\u0010x\u001a2\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(y\u0012\u0013\u0012\u00110\u0005¢\u0006\f\bN\u0012\b\bO\u0012\u0004\b\b(z\u0012\u0004\u0012\u00020\u00110S2$\u0010\u0081\u0001\u001a\u001f\u0012\u0015\u0012\u00130\u0082\u0001¢\u0006\r\bN\u0012\t\bO\u0012\u0005\b\b(\u0083\u0001\u0012\u0004\u0012\u00020\u00110\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0084\u0001"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/utils/PortfolioApplicationUtils;", "", "<init>", "()V", "LIFE_INSURANCE_MULTI_BRANCH_SUFFIX", "", "LIFE_INSURANCE_FIRST_BRANCH_SUFFIX", "getApplicationRow", "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", SentryBaseEvent.JsonKeys.BREADCRUMBS, "", "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioApplicationRow$Breadcrumb;", "updateExpandableStatus", "Lkotlin/Function1;", "", "", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "primaryCtaAction", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "secondaryCtaAction", "onCardClick", "Landroid/view/View;", "ctaDelete", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelLinkSimpleCta;", "getPortfolioErrorRow", "portfolioPreview", "Lcom/moneyfarm/domain/entities/account/AccountEntity$PortfolioPreview;", "accountProduct", "Lcom/moneyfarm/domain/entities/account/AccountProductEntity;", "primaryCta", "Lcom/moneyfarm/ui/models/UiModelCta;", "secondaryCta", "onRetry", "Lkotlin/Function0;", "getPortfolioRow", "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioRow;", "portfolio", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;", "portfolioLegacyId", "performanceSinceInception", "", "performanceYTD", "investmentType", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;", "investmentStrategy", "Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "investmentStyle", "Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;", "investmentAllocation", "Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;", "riskLevel", "", "maxPortfolioLevels", "modelPortfolioId", PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID, "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "payments", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity;", "paymentOrders", "Lcom/moneyfarm/domain/entities/payment/PaymentOrderEntity;", "investmentOrders", "Lcom/moneyfarm/domain/entities/payment/InvestmentOrdersEntity$InvestmentOrder;", "suggestionRules", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioProductType;", "", "Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;", "disinvestmentRequests", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "promotionInterests", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioPromotionInterestsEntity;", "cta", "firstTopUpNotificationCallback", "onTopUp", "Lkotlin/ParameterName;", "name", "portfolioId", "onReviewRecommendation", "onCancelDisinvestment", "Lkotlin/Function2;", "disinvestmentRequest", "onNavigateToPortfolioDetail", "Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;", "paymentStatus", "onDismissPerformanceAlert", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;Ljava/lang/String;Ljava/lang/Number;Ljava/lang/Number;Lcom/moneyfarm/domain/entities/account/AccountProductEntity;Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;Lcom/moneyfarm/domain/entities/product/InvestmentStyleEntity;Lcom/moneyfarm/domain/entities/product/InvestmentAllocationEntity;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lcom/moneyfarm/domain/entities/PlatformEntity;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/Map;Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolio/PortfolioPromotionInterestsEntity;Lcom/moneyfarm/ui/models/UiModelCta;Lkotlin/jvm/functions/Function1;Lcom/moneyfarm/ui/viewholder/ViewHolderState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioRow;", "getPortfolioDescription", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "hasCashInvestmentStyle", "(Lcom/moneyfarm/domain/entities/product/ProductEntity;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String;", "getIcons", "Lkotlin/Pair;", "Lcom/moneyfarm/ds/IconInterface;", "getTags", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "getNotifications", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelNotification;", "getTopUpNotifications", "getPendingPaymentsNotification", "getPerformanceAlertNotification", "onDismiss", "getStatusNotification", "getSuitabilityNotification", "topUpNotificationAmount", "Ljava/math/BigDecimal;", "checkForTopUpNotification", "getTopUpNotificationForMinimumOneTimePersonal", "rules", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;[Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;Lkotlin/jvm/functions/Function1;)Lcom/moneyfarm/sections/dashboard/shared/models/UiModelNotification;", "getTopUpNotificationForMandatoryMinimumMonthlyPersonal", "(Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;Lcom/moneyfarm/domain/entities/portfolio/PortfolioTypeEntity;[Lcom/moneyfarm/domain/entities/PortfolioConstraintCreation;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lcom/moneyfarm/sections/dashboard/shared/models/UiModelNotification;", "getOnBoardingHardCodedBreadCrumbs", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "applicationBreadcrumbs", "onShowTodoBottomSheet", "title", "markdown", "callback", "getWizardDrivenBreadCrumbs", "wizardType", "Lcom/moneyfarm/data/legacy/Wizard$Type;", "Lcom/moneyfarm/data/legacy/WizardBreadcrumb;", "applicationId", "onNavigate", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "route", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioApplicationUtils {
    public static final int $stable = 0;
    public static final PortfolioApplicationUtils INSTANCE = new PortfolioApplicationUtils();
    private static final String LIFE_INSURANCE_FIRST_BRANCH_SUFFIX = "ramoprimo";
    private static final String LIFE_INSURANCE_MULTI_BRANCH_SUFFIX = "multiramo";

    /* compiled from: PortfolioApplicationUtils.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;

        static {
            int[] iArr = new int[ProductEntity.values().length];
            try {
                iArr[ProductEntity.GiaAdvisory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductEntity.GiaDiscretionary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductEntity.IsaDiscretionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProductEntity.JisaDiscretionary.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProductEntity.PipDiscretionary.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionary.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionaryV2.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionaryV2FAD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProductEntity.LifeInsuranceDiscretionary.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProductEntity.GiaAdviceAndExecution.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ProductEntity.GiaExecutionOnly.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[ProductEntity.IsaExecutionOnly.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[ProductEntity.IsaCash.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[ProductEntity.Unknown.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[InvestmentStrategyEntity.values().length];
            try {
                iArr2[InvestmentStrategyEntity.Advisory.ordinal()] = 1;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[InvestmentStrategyEntity.Discretionary.ordinal()] = 2;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[InvestmentStrategyEntity.XO.ordinal()] = 3;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[InvestmentStrategyEntity.AdviceAndExecution.ordinal()] = 4;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[InvestmentAllocationEntity.values().length];
            try {
                iArr3[InvestmentAllocationEntity.Fixed.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr3[InvestmentAllocationEntity.Managed.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr3[InvestmentAllocationEntity.ManagedComponents.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr3[InvestmentAllocationEntity.Undefined.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[PaymentEntity.Status.values().length];
            try {
                iArr4[PaymentEntity.Status.Pending.ordinal()] = 1;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr4[PaymentEntity.Status.Clearing.ordinal()] = 2;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$3 = iArr4;
            int[] iArr5 = new int[PortfolioTypeEntity.values().length];
            try {
                iArr5[PortfolioTypeEntity.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr5[PortfolioTypeEntity.ISA.ordinal()] = 2;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr5[PortfolioTypeEntity.SIPP.ordinal()] = 3;
            } catch (NoSuchFieldError unused27) {
            }
            $EnumSwitchMapping$4 = iArr5;
            int[] iArr6 = new int[Wizard.Type.values().length];
            try {
                iArr6[Wizard.Type.ShareInvesting.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            $EnumSwitchMapping$5 = iArr6;
        }
    }

    private PortfolioApplicationUtils() {
    }

    public final PortfolioApplicationRow getApplicationRow(PortfolioApplicationEntity application, List<PortfolioApplicationRow.Breadcrumb> breadcrumbs, Function1<? super Boolean, Unit> updateExpandableStatus, ViewHolderState viewHolderState, UiModelCta.Action primaryCtaAction, UiModelCta.Action secondaryCtaAction, Function1<? super View, Unit> onCardClick, UiModelLinkSimpleCta ctaDelete) {
        String m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU;
        String m13388getDashboardPortfolioCardDiscoverProductsLinkJxLJQgU;
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(breadcrumbs, "breadcrumbs");
        Intrinsics.checkNotNullParameter(updateExpandableStatus, "updateExpandableStatus");
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        Intrinsics.checkNotNullParameter(primaryCtaAction, "primaryCtaAction");
        PortfolioApplicationRow.Type type = PortfolioApplicationRow.Type.PortfolioApplication;
        String applicationId = application.getApplicationId();
        String lifeInsuranceId = application.getProduct().getLifeInsuranceId();
        MfS.Companion companion = MfS.INSTANCE;
        switch (WhenMappings.$EnumSwitchMapping$0[application.getProduct().getType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU = MfSSmithersKey.INSTANCE.m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU();
                break;
            case 10:
            case 11:
            case 12:
                m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU = MfSSmithersKey.INSTANCE.m13408getDashboardPortfolioCardTitleShareInvestingJxLJQgU();
                break;
            case 13:
                m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU = MfSSmithersKey.INSTANCE.m13406getDashboardPortfolioCardTitleIsaCashJxLJQgU();
                break;
            case 14:
                m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU = MfSSmithersKey.INSTANCE.m17584getUndefinedJxLJQgU();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        String m12700smithersCeaDx_A = companion.m12700smithersCeaDx_A(m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU, new MfSParam[0]);
        String portfolioDescription = getPortfolioDescription(application.getProduct().getType(), application.getProduct().getInvestmentStyle() == InvestmentStyleEntity.Cash, application.getProduct().getRiskLevel(), application.getProduct().getMaxPortfolioLevels(), null);
        String portfolioName = application.getPortfolioName();
        UiModelCta uiModelCta = new UiModelCta(ButtonSimple.Style.PrimarySmall.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13030getApplicationActionsContinueCreationJxLJQgU(), new MfSParam[0]), primaryCtaAction);
        UiModelCta uiModelCta2 = null;
        switch (WhenMappings.$EnumSwitchMapping$0[application.getProduct().getType().ordinal()]) {
            case 10:
                m13388getDashboardPortfolioCardDiscoverProductsLinkJxLJQgU = MfSSmithersKey.INSTANCE.m13388getDashboardPortfolioCardDiscoverProductsLinkJxLJQgU();
                break;
            case 11:
            case 12:
                m13388getDashboardPortfolioCardDiscoverProductsLinkJxLJQgU = MfSSmithersKey.INSTANCE.m13389getDashboardPortfolioCardDiscoverStocksLinkJxLJQgU();
                break;
            default:
                m13388getDashboardPortfolioCardDiscoverProductsLinkJxLJQgU = null;
                break;
        }
        if (secondaryCtaAction != null && m13388getDashboardPortfolioCardDiscoverProductsLinkJxLJQgU != null) {
            uiModelCta2 = new UiModelCta(ButtonSimple.Style.SecondarySmall.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(m13388getDashboardPortfolioCardDiscoverProductsLinkJxLJQgU, new MfSParam[0]), secondaryCtaAction);
        }
        return new PortfolioApplicationRow(type, applicationId, lifeInsuranceId, m12700smithersCeaDx_A, portfolioDescription, portfolioName, uiModelCta, uiModelCta2, ctaDelete, getIcons(application.getProduct().getType(), application.getProduct().getInvestmentStyle(), application.getProduct().getInvestmentAllocation(), application.getProduct().getSatellites()), CollectionsKt.emptyList(), application.getProduct().getType(), viewHolderState, onCardClick, null, breadcrumbs, false, updateExpandableStatus, false, 344064, null);
    }

    public final PortfolioApplicationRow getPortfolioErrorRow(AccountEntity.PortfolioPreview portfolioPreview, AccountProductEntity accountProduct, UiModelCta primaryCta, UiModelCta secondaryCta, final Function0<Unit> onRetry) {
        String m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU;
        Intrinsics.checkNotNullParameter(portfolioPreview, "portfolioPreview");
        Intrinsics.checkNotNullParameter(accountProduct, "accountProduct");
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        PortfolioApplicationRow.Type type = PortfolioApplicationRow.Type.Portfolio;
        String id = portfolioPreview.getId();
        MfS.Companion companion = MfS.INSTANCE;
        int i = WhenMappings.$EnumSwitchMapping$1[accountProduct.getInvestmentStrategy().ordinal()];
        if (i == 1 || i == 2) {
            m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU = MfSSmithersKey.INSTANCE.m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU();
        } else {
            if (i != 3 && i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU = MfSSmithersKey.INSTANCE.m13408getDashboardPortfolioCardTitleShareInvestingJxLJQgU();
        }
        return new PortfolioApplicationRow(type, id, null, companion.m12700smithersCeaDx_A(m13407getDashboardPortfolioCardTitleManagedPortfoliosJxLJQgU, new MfSParam[0]), getPortfolioDescription(DomainmodelExtensionsKt.toProductEntity(accountProduct), false, null, null, null), portfolioPreview.getName(), primaryCta, secondaryCta, null, CollectionsKt.emptyList(), CollectionsKt.emptyList(), DomainmodelExtensionsKt.toProductEntity(accountProduct), ViewHolderState.ERROR, null, new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtils$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit portfolioErrorRow$lambda$1;
                portfolioErrorRow$lambda$1 = PortfolioApplicationUtils.getPortfolioErrorRow$lambda$1(Function0.this);
                return portfolioErrorRow$lambda$1;
            }
        }, null, false, null, false, 368640, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPortfolioErrorRow$lambda$1(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0162  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final PortfolioRow getPortfolioRow(PortfolioDefinition portfolio, String portfolioLegacyId, Number performanceSinceInception, Number performanceYTD, AccountProductEntity accountProduct, PortfolioTypeEntity investmentType, InvestmentStrategyEntity investmentStrategy, InvestmentStyleEntity investmentStyle, InvestmentAllocationEntity investmentAllocation, Integer riskLevel, Integer maxPortfolioLevels, String modelPortfolioId, List<String> satellites, PlatformEntity platform, List<PaymentEntity> payments, List<PaymentOrderEntity> paymentOrders, List<InvestmentOrdersEntity.InvestmentOrder> investmentOrders, Map<PortfolioProductType, PortfolioConstraintCreation[]> suggestionRules, List<? extends PortfolioDisinvestmentRequestEntity> disinvestmentRequests, PortfolioPromotionInterestsEntity promotionInterests, UiModelCta cta, final Function1<? super View, Unit> firstTopUpNotificationCallback, ViewHolderState viewHolderState, Function1<? super String, Unit> onTopUp, Function1<? super String, Unit> onReviewRecommendation, Function2<? super String, ? super PortfolioDisinvestmentRequestEntity, Unit> onCancelDisinvestment, Function2<? super PortfolioDefinition, ? super PaymentEntity.Status, Unit> onNavigateToPortfolioDetail, Function2<? super PortfolioDefinition, ? super PaymentEntity.Status, Unit> onDismissPerformanceAlert) {
        String firstInvestmentOn;
        String str;
        Pair pair;
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(accountProduct, "accountProduct");
        Intrinsics.checkNotNullParameter(investmentType, "investmentType");
        Intrinsics.checkNotNullParameter(investmentStrategy, "investmentStrategy");
        Intrinsics.checkNotNullParameter(investmentStyle, "investmentStyle");
        Intrinsics.checkNotNullParameter(investmentAllocation, "investmentAllocation");
        Intrinsics.checkNotNullParameter(satellites, "satellites");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(payments, "payments");
        Intrinsics.checkNotNullParameter(paymentOrders, "paymentOrders");
        Intrinsics.checkNotNullParameter(investmentOrders, "investmentOrders");
        Intrinsics.checkNotNullParameter(suggestionRules, "suggestionRules");
        Intrinsics.checkNotNullParameter(disinvestmentRequests, "disinvestmentRequests");
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        Intrinsics.checkNotNullParameter(onTopUp, "onTopUp");
        Intrinsics.checkNotNullParameter(onReviewRecommendation, "onReviewRecommendation");
        Intrinsics.checkNotNullParameter(onCancelDisinvestment, "onCancelDisinvestment");
        Intrinsics.checkNotNullParameter(onNavigateToPortfolioDetail, "onNavigateToPortfolioDetail");
        PaymentEntity.Status portfolioPaymentStatus = PortfolioApplicationUtilsKt.getPortfolioPaymentStatus(payments, portfolioLegacyId);
        ProductEntity productEntity = DomainmodelExtensionsKt.toProductEntity(accountProduct);
        PortfolioApplicationUtils portfolioApplicationUtils = INSTANCE;
        String portfolioDescription = portfolioApplicationUtils.getPortfolioDescription(productEntity, investmentStyle == InvestmentStyleEntity.Cash, riskLevel, maxPortfolioLevels, modelPortfolioId);
        String name = portfolio.getName();
        UiModelNotification uiModelNotification = null;
        String m12700smithersCeaDx_A = (WhenMappings.$EnumSwitchMapping$0[productEntity.ordinal()] == 13 || (firstInvestmentOn = portfolio.getFirstInvestmentOn()) == null) ? null : MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13402getDashboardPortfolioCardSinceDateJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.INSTANCE.formatDateShortMonthYear(firstInvestmentOn)));
        Number number = WhenMappings.$EnumSwitchMapping$0[productEntity.ordinal()] == 13 ? null : performanceSinceInception;
        Number number2 = WhenMappings.$EnumSwitchMapping$0[productEntity.ordinal()] == 13 ? null : performanceYTD;
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13409getDashboardPortfolioCardYtdJxLJQgU(), new MfSParam[0]);
        if (WhenMappings.$EnumSwitchMapping$0[productEntity.ordinal()] == 13) {
            String m12700smithersCeaDx_A3 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14126getIsaCashInterestRateJxLJQgU(), new MfSParam[0]);
            if (promotionInterests == null) {
                m12700smithersCeaDx_A3 = null;
            }
            if (m12700smithersCeaDx_A3 != null) {
                str = PortfolioApplicationUtilsKt.getIsaCashTotalInterestsRate(m12700smithersCeaDx_A3, promotionInterests, MfStringUtils.INSTANCE.parseServerDate(Calendar.getInstance()));
                String m12700smithersCeaDx_A4 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13395getDashboardPortfolioCardIsaCashInterestRateJxLJQgU(), new MfSParam[0]);
                List<Pair<IconInterface, Integer>> icons = portfolioApplicationUtils.getIcons(DomainmodelExtensionsKt.toProductEntity(accountProduct), investmentStyle, investmentAllocation, satellites);
                if (firstTopUpNotificationCallback != null) {
                    switch (WhenMappings.$EnumSwitchMapping$0[productEntity.ordinal()]) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 9:
                            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13382x9054b1db()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13378getDashboardPortfolioCardAddFundsCtaManagedPortfoliosJxLJQgU()));
                            break;
                        case 8:
                        case 14:
                            pair = null;
                            break;
                        case 10:
                            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13380x804aa414()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13376getDashboardPortfolioCardAddFundsCtaAdviceAndExecutionJxLJQgU()));
                            break;
                        case 11:
                        case 12:
                            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13383x6c4a3429()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13379getDashboardPortfolioCardAddFundsCtaShareInvestingJxLJQgU()));
                            break;
                        case 13:
                            pair = TuplesKt.to(MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13381getDashboardPortfolioCardAddFundsDescriptionIsaCashJxLJQgU()), MfSSmithersKey.m12702boximpl(MfSSmithersKey.INSTANCE.m13377getDashboardPortfolioCardAddFundsCtaIsaCashJxLJQgU()));
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    if (pair != null) {
                        uiModelNotification = new UiModelNotification(NotificationType.Info.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(((MfSSmithersKey) pair.component1()).m12710unboximpl(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(((MfSSmithersKey) pair.component2()).m12710unboximpl(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtils$$ExternalSyntheticLambda2
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                Function1.this.invoke(view);
                            }
                        }, null, 16, null);
                    }
                }
                return new PortfolioRow(portfolioDescription, name, m12700smithersCeaDx_A, accountProduct, portfolioLegacyId, portfolio, number, number2, m12700smithersCeaDx_A2, str, m12700smithersCeaDx_A4, disinvestmentRequests, platform, payments, paymentOrders, portfolioPaymentStatus, investmentOrders, suggestionRules, icons, cta, uiModelNotification, portfolioApplicationUtils.getNotifications(portfolio, portfolioLegacyId, investmentType, investmentStrategy, platform, payments, paymentOrders, portfolioPaymentStatus, investmentOrders, suggestionRules, disinvestmentRequests, onTopUp, onReviewRecommendation, onCancelDisinvestment, onDismissPerformanceAlert), onNavigateToPortfolioDetail, viewHolderState);
            }
        }
        str = null;
        String m12700smithersCeaDx_A42 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13395getDashboardPortfolioCardIsaCashInterestRateJxLJQgU(), new MfSParam[0]);
        List<Pair<IconInterface, Integer>> icons2 = portfolioApplicationUtils.getIcons(DomainmodelExtensionsKt.toProductEntity(accountProduct), investmentStyle, investmentAllocation, satellites);
        if (firstTopUpNotificationCallback != null) {
        }
        return new PortfolioRow(portfolioDescription, name, m12700smithersCeaDx_A, accountProduct, portfolioLegacyId, portfolio, number, number2, m12700smithersCeaDx_A2, str, m12700smithersCeaDx_A42, disinvestmentRequests, platform, payments, paymentOrders, portfolioPaymentStatus, investmentOrders, suggestionRules, icons2, cta, uiModelNotification, portfolioApplicationUtils.getNotifications(portfolio, portfolioLegacyId, investmentType, investmentStrategy, platform, payments, paymentOrders, portfolioPaymentStatus, investmentOrders, suggestionRules, disinvestmentRequests, onTopUp, onReviewRecommendation, onCancelDisinvestment, onDismissPerformanceAlert), onNavigateToPortfolioDetail, viewHolderState);
    }

    public final String getPortfolioDescription(ProductEntity product, boolean hasCashInvestmentStyle, Integer riskLevel, Integer maxPortfolioLevels, String modelPortfolioId) {
        Intrinsics.checkNotNullParameter(product, "product");
        if (product != ProductEntity.LifeInsuranceDiscretionary) {
            if (CollectionsKt.listOf((Object[]) new ProductEntity[]{ProductEntity.PipDiscretionary, ProductEntity.IsaCash}).contains(product) || hasCashInvestmentStyle || riskLevel == null || maxPortfolioLevels == null) {
                return isNotAttached.getDescription(product);
            }
            return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13394getDashboardPortfolioCardInfoJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Level.INSTANCE, riskLevel.intValue()), new MfSParam((MfSParam.Key) MfSParam.Key.Total.INSTANCE, maxPortfolioLevels.intValue()), new MfSParam(MfSParam.Key.Name.INSTANCE, isNotAttached.getDescription(product)));
        }
        if (modelPortfolioId != null && StringsKt.endsWith$default(modelPortfolioId, LIFE_INSURANCE_MULTI_BRANCH_SUFFIX, false, 2, (Object) null)) {
            return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16039getPortfolioTypeDisplayLIFEINSURANCEMultiBranchJxLJQgU(), new MfSParam[0]);
        }
        if (modelPortfolioId != null && StringsKt.endsWith$default(modelPortfolioId, LIFE_INSURANCE_FIRST_BRANCH_SUFFIX, false, 2, (Object) null)) {
            return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16038getPortfolioTypeDisplayLIFEINSURANCEFirstBranchJxLJQgU(), new MfSParam[0]);
        }
        return isNotAttached.getDescription(product);
    }

    private static final Pair<HugeIcons, Integer> getIcons$getInvestmentAllocationIcon(InvestmentAllocationEntity investmentAllocationEntity) {
        int i = WhenMappings.$EnumSwitchMapping$2[investmentAllocationEntity.ordinal()];
        if (i == 1) {
            return TuplesKt.to(HugeIcons.INSTANCE.getIcon("calendar-03"), Integer.valueOf(R.color.InterfaceNeutralStrong));
        }
        if (i == 2 || i == 3 || i == 4) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final Pair<HugeIcons, Integer> getIcons$getThematicsIcon(List<String> list) {
        if (list.isEmpty()) {
            return null;
        }
        return TuplesKt.to(HugeIcons.INSTANCE.getIcon("pie-chart"), Integer.valueOf(R.color.InterfaceFeedbackTipStrong));
    }

    private final List<Pair<IconInterface, Integer>> getIcons(ProductEntity product, InvestmentStyleEntity investmentStyle, InvestmentAllocationEntity investmentAllocation, List<String> satellites) {
        if (product != ProductEntity.LifeInsuranceDiscretionary && product != ProductEntity.IsaCash) {
            if (product == ProductEntity.PipDiscretionary) {
                return CollectionsKt.listOf(TuplesKt.to(HugeIcons.INSTANCE.getIcon("leaf-03"), Integer.valueOf(R.color.FeatureEsgStrong)));
            }
            if (investmentStyle == InvestmentStyleEntity.ESG) {
                return CollectionsKt.listOfNotNull((Object[]) new Pair[]{getIcons$getInvestmentAllocationIcon(investmentAllocation), TuplesKt.to(HugeIcons.INSTANCE.getIcon("leaf-03"), Integer.valueOf(R.color.FeatureEsgStrong)), getIcons$getThematicsIcon(satellites)});
            }
            if (investmentStyle == InvestmentStyleEntity.Classic) {
                return CollectionsKt.listOfNotNull((Object[]) new Pair[]{getIcons$getInvestmentAllocationIcon(investmentAllocation), getIcons$getThematicsIcon(satellites)});
            }
            if (investmentStyle == InvestmentStyleEntity.Cash) {
                return CollectionsKt.listOf(TuplesKt.to(HugeIcons.INSTANCE.getIcon("square-lock-add-02"), Integer.valueOf(R.color.InterfaceFeedbackWarningStrong)));
            }
            return CollectionsKt.emptyList();
        }
        return CollectionsKt.emptyList();
    }

    private static final UiModelTag getTags$getInvestmentAllocationTag(InvestmentAllocationEntity investmentAllocationEntity) {
        int i = WhenMappings.$EnumSwitchMapping$2[investmentAllocationEntity.ordinal()];
        if (i == 1) {
            return new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16005getPortfolioTagFixedJxLJQgU(), new MfSParam[0]), TagView.Style.Neutral.INSTANCE, null, null, 12, null);
        }
        if (i == 2) {
            return new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16008getPortfolioTagManagedJxLJQgU(), new MfSParam[0]), TagView.Style.Neutral.INSTANCE, null, null, 12, null);
        }
        if (i == 3 || i == 4) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final UiModelTag getTags$getThematicsTag(List<String> list) {
        if (list.isEmpty()) {
            return null;
        }
        return new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16011getPortfolioTagThematicJxLJQgU(), new MfSParam[0]), TagView.Style.Tip.INSTANCE, null, null, 12, null);
    }

    private final List<UiModelTag> getTags(ProductEntity product, InvestmentStyleEntity investmentStyle, InvestmentAllocationEntity investmentAllocation, List<String> satellites) {
        if (product == ProductEntity.LifeInsuranceDiscretionary) {
            UiModelTag[] uiModelTagArr = new UiModelTag[2];
            uiModelTagArr[0] = new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16008getPortfolioTagManagedJxLJQgU(), new MfSParam[0]), TagView.Style.Neutral.INSTANCE, null, null, 12, null);
            uiModelTagArr[1] = investmentStyle == InvestmentStyleEntity.Classic ? new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16003getPortfolioTagClassicJxLJQgU(), new MfSParam[0]), TagView.Style.Neutral.INSTANCE, null, null, 12, null) : null;
            return CollectionsKt.listOfNotNull((Object[]) uiModelTagArr);
        }
        if (product == ProductEntity.PipDiscretionary) {
            return CollectionsKt.listOf((Object[]) new UiModelTag[]{new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16008getPortfolioTagManagedJxLJQgU(), new MfSParam[0]), TagView.Style.Neutral.INSTANCE, null, null, 12, null), new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16004getPortfolioTagEsgJxLJQgU(), new MfSParam[0]), TagView.Style.Positive.INSTANCE, null, null, 12, null)});
        }
        if (investmentStyle == InvestmentStyleEntity.ESG) {
            return CollectionsKt.listOfNotNull((Object[]) new UiModelTag[]{getTags$getInvestmentAllocationTag(investmentAllocation), new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16004getPortfolioTagEsgJxLJQgU(), new MfSParam[0]), TagView.Style.Positive.INSTANCE, null, null, 12, null), getTags$getThematicsTag(satellites)});
        }
        if (investmentStyle == InvestmentStyleEntity.Classic) {
            return CollectionsKt.listOfNotNull((Object[]) new UiModelTag[]{getTags$getInvestmentAllocationTag(investmentAllocation), new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16003getPortfolioTagClassicJxLJQgU(), new MfSParam[0]), TagView.Style.Neutral.INSTANCE, null, null, 12, null), getTags$getThematicsTag(satellites)});
        }
        if (investmentStyle == InvestmentStyleEntity.Cash) {
            return CollectionsKt.listOf(new UiModelTag(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16002getPortfolioTagCashJxLJQgU(), new MfSParam[0]), TagView.Style.Neutral.INSTANCE, null, null, 12, null));
        }
        return CollectionsKt.emptyList();
    }

    public final List<UiModelNotification> getNotifications(PortfolioDefinition portfolio, String portfolioLegacyId, PortfolioTypeEntity investmentType, InvestmentStrategyEntity investmentStrategy, PlatformEntity platform, List<PaymentEntity> payments, List<PaymentOrderEntity> paymentOrders, PaymentEntity.Status paymentStatus, List<InvestmentOrdersEntity.InvestmentOrder> investmentOrders, Map<PortfolioProductType, PortfolioConstraintCreation[]> suggestionRules, List<? extends PortfolioDisinvestmentRequestEntity> disinvestmentRequests, Function1<? super String, Unit> onTopUp, Function1<? super String, Unit> onReviewRecommendation, Function2<? super String, ? super PortfolioDisinvestmentRequestEntity, Unit> onCancelDisinvestment, Function2<? super PortfolioDefinition, ? super PaymentEntity.Status, Unit> onDismissPerformanceAlert) {
        Intrinsics.checkNotNullParameter(portfolio, "portfolio");
        Intrinsics.checkNotNullParameter(investmentType, "investmentType");
        Intrinsics.checkNotNullParameter(investmentStrategy, "investmentStrategy");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(payments, "payments");
        Intrinsics.checkNotNullParameter(paymentOrders, "paymentOrders");
        Intrinsics.checkNotNullParameter(investmentOrders, "investmentOrders");
        Intrinsics.checkNotNullParameter(suggestionRules, "suggestionRules");
        Intrinsics.checkNotNullParameter(disinvestmentRequests, "disinvestmentRequests");
        Intrinsics.checkNotNullParameter(onTopUp, "onTopUp");
        Intrinsics.checkNotNullParameter(onReviewRecommendation, "onReviewRecommendation");
        Intrinsics.checkNotNullParameter(onCancelDisinvestment, "onCancelDisinvestment");
        ArrayList arrayList = new ArrayList();
        PortfolioApplicationUtils portfolioApplicationUtils = INSTANCE;
        UiModelNotification performanceAlertNotification = portfolioApplicationUtils.getPerformanceAlertNotification(portfolio, paymentStatus, onDismissPerformanceAlert);
        if (performanceAlertNotification != null) {
            arrayList.add(performanceAlertNotification);
        }
        UiModelNotification suitabilityNotification = portfolioApplicationUtils.getSuitabilityNotification(portfolio, onReviewRecommendation);
        if (suitabilityNotification != null) {
            arrayList.add(suitabilityNotification);
        }
        arrayList.addAll(portfolioApplicationUtils.getTopUpNotifications(platform, portfolio, investmentType, investmentStrategy, paymentOrders, investmentOrders, suggestionRules, disinvestmentRequests, onTopUp));
        UiModelNotification pendingPaymentsNotification = portfolioApplicationUtils.getPendingPaymentsNotification(payments, portfolioLegacyId);
        if (pendingPaymentsNotification != null) {
            arrayList.add(pendingPaymentsNotification);
        }
        UiModelNotification statusNotification = portfolioApplicationUtils.getStatusNotification(portfolio.getId(), disinvestmentRequests, onCancelDisinvestment);
        if (statusNotification != null) {
            arrayList.add(statusNotification);
        }
        return arrayList;
    }

    private final List<UiModelNotification> getTopUpNotifications(PlatformEntity platform, PortfolioDefinition portfolio, PortfolioTypeEntity investmentType, InvestmentStrategyEntity investmentStrategy, List<PaymentOrderEntity> paymentOrders, List<InvestmentOrdersEntity.InvestmentOrder> investmentOrders, Map<PortfolioProductType, PortfolioConstraintCreation[]> suggestionRules, List<? extends PortfolioDisinvestmentRequestEntity> disinvestmentRequests, Function1<? super String, Unit> onTopUp) {
        if (!(portfolio instanceof PortfolioEntity) || !checkForTopUpNotification(portfolio, disinvestmentRequests)) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        PortfolioConstraintCreation[] portfolioConstraintCreationArr = suggestionRules.get(PortfolioProductType.INSTANCE.from(platform, investmentType, investmentStrategy));
        if (portfolioConstraintCreationArr != null) {
            PortfolioApplicationUtils portfolioApplicationUtils = INSTANCE;
            UiModelNotification topUpNotificationForMinimumOneTimePersonal = portfolioApplicationUtils.getTopUpNotificationForMinimumOneTimePersonal(portfolio, investmentType, portfolioConstraintCreationArr, onTopUp);
            if (topUpNotificationForMinimumOneTimePersonal != null) {
                arrayList.add(topUpNotificationForMinimumOneTimePersonal);
            }
            UiModelNotification topUpNotificationForMandatoryMinimumMonthlyPersonal = portfolioApplicationUtils.getTopUpNotificationForMandatoryMinimumMonthlyPersonal(portfolio, investmentType, portfolioConstraintCreationArr, paymentOrders, investmentOrders, onTopUp);
            if (topUpNotificationForMandatoryMinimumMonthlyPersonal != null) {
                arrayList.add(topUpNotificationForMandatoryMinimumMonthlyPersonal);
            }
        }
        return arrayList;
    }

    private final UiModelNotification getPendingPaymentsNotification(List<PaymentEntity> payments, String portfolioLegacyId) {
        PaymentEntity.Status portfolioPaymentStatus = PortfolioApplicationUtilsKt.getPortfolioPaymentStatus(payments, portfolioLegacyId);
        int i = portfolioPaymentStatus == null ? -1 : WhenMappings.$EnumSwitchMapping$3[portfolioPaymentStatus.ordinal()];
        if (i == 1 || i == 2) {
            return new UiModelNotification(NotificationType.Info.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(DomainmodelExtensionsKt.getNotificationLabel(portfolioPaymentStatus), new MfSParam[0]), null, null, null, 28, null);
        }
        return null;
    }

    private final UiModelNotification getPerformanceAlertNotification(final PortfolioDefinition portfolio, final PaymentEntity.Status paymentStatus, final Function2<? super PortfolioDefinition, ? super PaymentEntity.Status, Unit> onDismiss) {
        if (onDismiss != null) {
            return new UiModelNotification(NotificationType.Tip.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13400getDashboardPortfolioCardPerformanceAnalysisToolAlertJxLJQgU(), new MfSParam[0]), null, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtils$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function2.this.invoke(portfolio, paymentStatus);
                }
            }, 12, null);
        }
        return null;
    }

    private final UiModelNotification getStatusNotification(final String portfolioId, List<? extends PortfolioDisinvestmentRequestEntity> disinvestmentRequests, final Function2<? super String, ? super PortfolioDisinvestmentRequestEntity, Unit> onCancelDisinvestment) {
        if (disinvestmentRequests.isEmpty()) {
            return null;
        }
        final PortfolioDisinvestmentRequestEntity portfolioDisinvestmentRequestEntity = (PortfolioDisinvestmentRequestEntity) CollectionsKt.first((List) disinvestmentRequests);
        return new UiModelNotification(NotificationType.Info.INSTANCE, getReadableAddress.getLabel(portfolioDisinvestmentRequestEntity), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13897getGenericCtaCancelJxLJQgU(), new MfSParam[0]), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtils$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function2.this.invoke(portfolioId, portfolioDisinvestmentRequestEntity);
            }
        }, 8, null);
    }

    private final UiModelNotification getSuitabilityNotification(final PortfolioDefinition portfolio, final Function1<? super String, Unit> onReviewRecommendation) {
        if ((portfolio instanceof PortfolioEntity) && isNotAttached.isUnsuitable((PortfolioEntity) portfolio)) {
            return new UiModelNotification(NotificationType.Warning.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13384getDashboardPortfolioCardAlertReviewJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13385getDashboardPortfolioCardAlertReviewCtaJxLJQgU(), new MfSParam[0]), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtils$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioApplicationUtils.getSuitabilityNotification$lambda$22(Function1.this, portfolio, view);
                }
            }, 8, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSuitabilityNotification$lambda$22(Function1 function1, PortfolioDefinition portfolioDefinition, View view) {
        function1.invoke(portfolioDefinition.getId());
    }

    private final BigDecimal topUpNotificationAmount(PortfolioDefinition portfolioDefinition) {
        return isNotAttached.bigDecimal(portfolioDefinition.getNetContribution());
    }

    private final boolean checkForTopUpNotification(PortfolioDefinition portfolioDefinition, List<? extends PortfolioDisinvestmentRequestEntity> list) {
        return topUpNotificationAmount(portfolioDefinition).doubleValue() > 0.0d && list.isEmpty();
    }

    private final UiModelNotification getTopUpNotificationForMinimumOneTimePersonal(final PortfolioDefinition portfolio, PortfolioTypeEntity investmentType, PortfolioConstraintCreation[] rules, final Function1<? super String, Unit> onTopUp) {
        PortfolioConstraintCreation.Reason reason;
        String m13393getDashboardPortfolioCardGiaTopUpRequiredJxLJQgU;
        PortfolioConstraintCreation portfolioConstraintCreation;
        if (portfolio instanceof XoPortfolioEntity) {
            return null;
        }
        int i = WhenMappings.$EnumSwitchMapping$4[investmentType.ordinal()];
        if (i == 1) {
            reason = PortfolioConstraintCreation.Reason.MinimumOneTimePersonalContributionAmount;
            m13393getDashboardPortfolioCardGiaTopUpRequiredJxLJQgU = MfSSmithersKey.INSTANCE.m13393getDashboardPortfolioCardGiaTopUpRequiredJxLJQgU();
        } else if (i == 2) {
            reason = PortfolioConstraintCreation.Reason.MinimumOneTimePersonalContributionAmount;
            m13393getDashboardPortfolioCardGiaTopUpRequiredJxLJQgU = MfSSmithersKey.INSTANCE.m13397getDashboardPortfolioCardIsaTopUpRequiredJxLJQgU();
        } else {
            if (i != 3) {
                return null;
            }
            reason = PortfolioConstraintCreation.Reason.SippMinimumOneTimePersonalContributionAmount;
            m13393getDashboardPortfolioCardGiaTopUpRequiredJxLJQgU = MfSSmithersKey.INSTANCE.m13404getDashboardPortfolioCardSippTopUpRequiredJxLJQgU();
        }
        int length = rules.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                portfolioConstraintCreation = null;
                break;
            }
            portfolioConstraintCreation = rules[i2];
            if (portfolioConstraintCreation.getReason() == reason && INSTANCE.topUpNotificationAmount(portfolio).compareTo(portfolioConstraintCreation.getRange().getMin()) < 0 && isNotAttached.bigDecimal(portfolio.getMarketValue()).compareTo(portfolioConstraintCreation.getRange().getMin()) < 0) {
                break;
            }
            i2++;
        }
        if (portfolioConstraintCreation != null) {
            return new UiModelNotification(NotificationType.Warning.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(m13393getDashboardPortfolioCardGiaTopUpRequiredJxLJQgU, new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13319getDashboardActionButtonsAddFundsJxLJQgU(), new MfSParam[0]), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtils$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioApplicationUtils.getTopUpNotificationForMinimumOneTimePersonal$lambda$25$lambda$24(Function1.this, portfolio, view);
                }
            }, 8, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTopUpNotificationForMinimumOneTimePersonal$lambda$25$lambda$24(Function1 function1, PortfolioDefinition portfolioDefinition, View view) {
        function1.invoke(portfolioDefinition.getId());
    }

    private final UiModelNotification getTopUpNotificationForMandatoryMinimumMonthlyPersonal(final PortfolioDefinition portfolio, PortfolioTypeEntity investmentType, PortfolioConstraintCreation[] rules, List<PaymentOrderEntity> paymentOrders, List<InvestmentOrdersEntity.InvestmentOrder> investmentOrders, final Function1<? super String, Unit> onTopUp) {
        String m13392getDashboardPortfolioCardGiaTopUpRecommendedJxLJQgU;
        PortfolioConstraintCreation portfolioConstraintCreation;
        PortfolioConstraintCreation.Filter filter;
        PortfolioConstraintAmountRange range;
        PortfolioConstraintCreation.Reason reason = PortfolioConstraintCreation.Reason.MandatoryMinimumMonthlyPersonalContributionAmount;
        int i = WhenMappings.$EnumSwitchMapping$4[investmentType.ordinal()];
        if (i == 1) {
            m13392getDashboardPortfolioCardGiaTopUpRecommendedJxLJQgU = MfSSmithersKey.INSTANCE.m13392getDashboardPortfolioCardGiaTopUpRecommendedJxLJQgU();
        } else if (i == 2) {
            m13392getDashboardPortfolioCardGiaTopUpRecommendedJxLJQgU = MfSSmithersKey.INSTANCE.m13396getDashboardPortfolioCardIsaTopUpRecommendedJxLJQgU();
        } else {
            if (i != 3) {
                return null;
            }
            m13392getDashboardPortfolioCardGiaTopUpRecommendedJxLJQgU = MfSSmithersKey.INSTANCE.m13403getDashboardPortfolioCardSippTopUpRecommendedJxLJQgU();
        }
        int length = rules.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                portfolioConstraintCreation = null;
                break;
            }
            portfolioConstraintCreation = rules[i2];
            if (portfolioConstraintCreation.getReason() == reason && (filter = portfolioConstraintCreation.getFilter()) != null && (range = filter.getRange()) != null && range.contains(isNotAttached.bigDecimal(portfolio.getMarketValue())) && range.contains(INSTANCE.topUpNotificationAmount(portfolio))) {
                BigDecimal valueOf = BigDecimal.valueOf(0L);
                Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                Iterator<T> it = paymentOrders.iterator();
                while (it.hasNext()) {
                    valueOf = valueOf.add(isNotAttached.bigDecimal(((PaymentOrderEntity) it.next()).getAmount()));
                    Intrinsics.checkNotNullExpressionValue(valueOf, "add(...)");
                }
                BigDecimal valueOf2 = BigDecimal.valueOf(0L);
                Intrinsics.checkNotNullExpressionValue(valueOf2, "valueOf(...)");
                Iterator<T> it2 = investmentOrders.iterator();
                while (it2.hasNext()) {
                    valueOf2 = valueOf2.add(isNotAttached.bigDecimal(((InvestmentOrdersEntity.InvestmentOrder) it2.next()).getAmount()));
                    Intrinsics.checkNotNullExpressionValue(valueOf2, "add(...)");
                }
                BigDecimal add = valueOf.add(valueOf2);
                Intrinsics.checkNotNullExpressionValue(add, "add(...)");
                if (!portfolioConstraintCreation.checkAmount(add)) {
                    break;
                }
            }
            i2++;
        }
        if (portfolioConstraintCreation != null) {
            return new UiModelNotification(NotificationType.Info.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(m13392getDashboardPortfolioCardGiaTopUpRecommendedJxLJQgU, new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13319getDashboardActionButtonsAddFundsJxLJQgU(), new MfSParam[0]), null, new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtils$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioApplicationUtils.getTopUpNotificationForMandatoryMinimumMonthlyPersonal$lambda$31$lambda$30(Function1.this, portfolio, view);
                }
            }, 8, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTopUpNotificationForMandatoryMinimumMonthlyPersonal$lambda$31$lambda$30(Function1 function1, PortfolioDefinition portfolioDefinition, View view) {
        function1.invoke(portfolioDefinition.getId());
    }

    public final List<PortfolioApplicationRow.Breadcrumb> getOnBoardingHardCodedBreadCrumbs(UserEntity user, boolean applicationBreadcrumbs, final Function2<? super String, ? super String, Unit> onShowTodoBottomSheet, Function0<Unit> callback) {
        Pair pair;
        Pair pair2;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(onShowTodoBottomSheet, "onShowTodoBottomSheet");
        Intrinsics.checkNotNullParameter(callback, "callback");
        List createListBuilder = CollectionsKt.createListBuilder();
        if (applicationBreadcrumbs) {
            if (user.getInvestorProfile() == null) {
                pair = TuplesKt.to(PortfolioApplicationRow.Breadcrumb.State.Progress, callback);
                pair2 = TuplesKt.to(PortfolioApplicationRow.Breadcrumb.State.Todo, new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtils$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onBoardingHardCodedBreadCrumbs$lambda$33$lambda$32;
                        onBoardingHardCodedBreadCrumbs$lambda$33$lambda$32 = PortfolioApplicationUtils.getOnBoardingHardCodedBreadCrumbs$lambda$33$lambda$32(Function2.this);
                        return onBoardingHardCodedBreadCrumbs$lambda$33$lambda$32;
                    }
                });
            } else {
                pair = TuplesKt.to(PortfolioApplicationRow.Breadcrumb.State.Done, null);
                pair2 = TuplesKt.to(PortfolioApplicationRow.Breadcrumb.State.Progress, callback);
            }
        } else {
            pair = TuplesKt.to(PortfolioApplicationRow.Breadcrumb.State.Done, null);
            pair2 = TuplesKt.to(PortfolioApplicationRow.Breadcrumb.State.Done, null);
        }
        createListBuilder.add(new PortfolioApplicationRow.Breadcrumb(MfSSmithersKey.INSTANCE.m14447getOnboardingBreadcrumbsDiscoverYourProfileTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m14446getOnboardingBreadcrumbsDiscoverYourProfileSubtitleJxLJQgU(), (PortfolioApplicationRow.Breadcrumb.State) pair.getFirst(), (Function0) pair.getSecond()));
        createListBuilder.add(new PortfolioApplicationRow.Breadcrumb(MfSSmithersKey.INSTANCE.m14453getOnboardingBreadcrumbsPrepareYourInvestmentTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m14452getOnboardingBreadcrumbsPrepareYourInvestmentSubtitleJxLJQgU(), (PortfolioApplicationRow.Breadcrumb.State) pair2.getFirst(), (Function0) pair2.getSecond()));
        return CollectionsKt.build(createListBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getOnBoardingHardCodedBreadCrumbs$lambda$33$lambda$32(Function2 function2) {
        function2.invoke(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14453getOnboardingBreadcrumbsPrepareYourInvestmentTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14451getOnboardingBreadcrumbsPrepareYourInvestmentMarkdownJxLJQgU(), new MfSParam[0]));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<PortfolioApplicationRow.Breadcrumb> getWizardDrivenBreadCrumbs(final Wizard.Type wizardType, List<WizardBreadcrumb> breadcrumbs, final String applicationId, final Function2<? super String, ? super String, Unit> onShowTodoBottomSheet, final Function1<? super AppRoute.RouteTo, Unit> onNavigate) {
        PortfolioApplicationRow.Breadcrumb.State state;
        Intrinsics.checkNotNullParameter(wizardType, "wizardType");
        Intrinsics.checkNotNullParameter(breadcrumbs, "breadcrumbs");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(onShowTodoBottomSheet, "onShowTodoBottomSheet");
        Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
        List<WizardBreadcrumb> list = breadcrumbs;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (final WizardBreadcrumb wizardBreadcrumb : list) {
            Function0 function0 = null;
            if (wizardBreadcrumb.getStatus() == WizardBreadcrumb.Status.DONE) {
                state = PortfolioApplicationRow.Breadcrumb.State.Done;
            } else {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((WizardBreadcrumb) next).getStatus() == WizardBreadcrumb.Status.TODO) {
                        function0 = next;
                        break;
                    }
                }
                if (Intrinsics.areEqual(wizardBreadcrumb, function0)) {
                    state = PortfolioApplicationRow.Breadcrumb.State.Progress;
                    function0 = new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtils$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit wizardDrivenBreadCrumbs$lambda$37$lambda$35;
                            wizardDrivenBreadCrumbs$lambda$37$lambda$35 = PortfolioApplicationUtils.getWizardDrivenBreadCrumbs$lambda$37$lambda$35(Function1.this, wizardType, applicationId);
                            return wizardDrivenBreadCrumbs$lambda$37$lambda$35;
                        }
                    };
                } else {
                    state = PortfolioApplicationRow.Breadcrumb.State.Todo;
                    function0 = new Function0() { // from class: com.moneyfarm.sections.dashboard.shared.utils.PortfolioApplicationUtils$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit wizardDrivenBreadCrumbs$lambda$37$lambda$36;
                            wizardDrivenBreadCrumbs$lambda$37$lambda$36 = PortfolioApplicationUtils.getWizardDrivenBreadCrumbs$lambda$37$lambda$36(Function2.this, wizardBreadcrumb);
                            return wizardDrivenBreadCrumbs$lambda$37$lambda$36;
                        }
                    };
                }
            }
            arrayList.add(new PortfolioApplicationRow.Breadcrumb(wizardBreadcrumb.getTitle(), wizardBreadcrumb.getSubtitle(), state, function0));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getWizardDrivenBreadCrumbs$lambda$37$lambda$35(Function1 function1, Wizard.Type type, String str) {
        AppRoute.RouteTo routeToOnBoardingCallback;
        if (WhenMappings.$EnumSwitchMapping$5[type.ordinal()] != 1) {
            routeToOnBoardingCallback = new AppRoute.RouteToOnBoardingCallback("?applicationId=" + str);
        } else {
            routeToOnBoardingCallback = new AppRoute.RouteToWizardShareInvesting("?applicationId=" + str);
        }
        function1.invoke(routeToOnBoardingCallback);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getWizardDrivenBreadCrumbs$lambda$37$lambda$36(Function2 function2, WizardBreadcrumb wizardBreadcrumb) {
        function2.invoke(MfS.INSTANCE.smithers(wizardBreadcrumb.getTitle(), new MfSParam[0]), MfS.INSTANCE.smithers(wizardBreadcrumb.getMarkdown(), new MfSParam[0]));
        return Unit.INSTANCE;
    }
}
