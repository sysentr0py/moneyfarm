package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLegalRequirementsEntity;
import com.moneyfarm.navigation.routing.RouteById;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \r2\u00020\u0001:\t\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015B\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0001X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\u0082\u0001\b\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "Lcom/moneyfarm/navigation/routing/RouteById;", "id", "", "<init>", "(I)V", "popBackStack", "", "getPopBackStack", "()Z", "parentRoute", "getParentRoute", "()Lcom/moneyfarm/navigation/routing/RouteById;", "Companion", "Placeholder", "Error", "ErrorStatus", "DocumentUpdateSubmitted", "Questionnaire", "Proposal", "Contract", "Funding", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$DocumentUpdateSubmitted;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Error;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$ErrorStatus;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Funding;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Placeholder;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Proposal;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class LifeInsurancePortfolioApplicationRoute extends RouteById {
    public static final int $stable = 0;
    public static final String BANK_TRANSFER_AMOUNT = "amount";
    public static final String BIOMETRIC_DATA_USAGE_AGREEMENT = "biometricDataUsageAgreement";
    public static final String BROKERAGE_MANDATE_SIGNED = "brokerage_mandate_signed";
    public static final String ERROR_REASON = "error_reason";
    public static final String LIFE_INSURANCE_ID = "lifeInsuranceId";
    public static final String TERMS_AND_CONDITIONS_AGREEMENT = "termsAndConditionsAgreement";
    private static final LifeInsurancePortfolioApplicationRoute$Companion$rootRoute$1 rootRoute;
    private final boolean popBackStack;

    public /* synthetic */ LifeInsurancePortfolioApplicationRoute(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    public abstract RouteById getParentRoute();

    private LifeInsurancePortfolioApplicationRoute(int i) {
        super(i);
    }

    public boolean getPopBackStack() {
        return this.popBackStack;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute$Companion$rootRoute$1] */
    static {
        final int i = R.id.life_insurance_application_flow;
        rootRoute = new RouteById(i) { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute$Companion$rootRoute$1
        };
    }

    /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Placeholder;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "<init>", "()V", "parentRoute", "Lcom/moneyfarm/navigation/routing/RouteById;", "getParentRoute", "()Lcom/moneyfarm/navigation/routing/RouteById;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Placeholder extends LifeInsurancePortfolioApplicationRoute {
        public static final int $stable = 0;
        public static final Placeholder INSTANCE = new Placeholder();

        private Placeholder() {
            super(R.id.lifeInsurancePortfolioApplicationLoadingFragment, null);
        }

        @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute
        public RouteById getParentRoute() {
            return LifeInsurancePortfolioApplicationRoute.rootRoute;
        }
    }

    /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Error;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "<init>", "()V", "parentRoute", "Lcom/moneyfarm/navigation/routing/RouteById;", "getParentRoute", "()Lcom/moneyfarm/navigation/routing/RouteById;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Error extends LifeInsurancePortfolioApplicationRoute {
        public static final int $stable = 0;
        public static final Error INSTANCE = new Error();

        private Error() {
            super(R.id.lifeInsurancePortfolioApplicationErrorFragment, null);
        }

        @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute
        public RouteById getParentRoute() {
            return LifeInsurancePortfolioApplicationRoute.rootRoute;
        }
    }

    /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$ErrorStatus;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "reason", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$ErrorStatus$Reason;", "<init>", "(Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$ErrorStatus$Reason;)V", "getReason", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$ErrorStatus$Reason;", "parentRoute", "Lcom/moneyfarm/navigation/routing/RouteById;", "getParentRoute", "()Lcom/moneyfarm/navigation/routing/RouteById;", "getBundle", "Landroid/os/Bundle;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "Reason", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ErrorStatus extends LifeInsurancePortfolioApplicationRoute {
        public static final int $stable = 0;
        private final Reason reason;

        public static /* synthetic */ ErrorStatus copy$default(ErrorStatus errorStatus, Reason reason, int i, Object obj) {
            if ((i & 1) != 0) {
                reason = errorStatus.reason;
            }
            return errorStatus.copy(reason);
        }

        /* renamed from: component1, reason: from getter */
        public final Reason getReason() {
            return this.reason;
        }

        public final ErrorStatus copy(Reason reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new ErrorStatus(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ErrorStatus) && this.reason == ((ErrorStatus) other).reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "ErrorStatus(reason=" + this.reason + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ErrorStatus(Reason reason) {
            super(R.id.lifeInsuranceApplicationErrorStatusFragment, null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final Reason getReason() {
            return this.reason;
        }

        @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute
        public RouteById getParentRoute() {
            return LifeInsurancePortfolioApplicationRoute.rootRoute;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$ErrorStatus$Reason;", "", "<init>", "(Ljava/lang/String;I)V", "AmlRequired", "ApplicationExpired", "NotEligible", "IdDocumentExpired", "Generic", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Reason {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Reason[] $VALUES;
            public static final Reason AmlRequired = new Reason("AmlRequired", 0);
            public static final Reason ApplicationExpired = new Reason("ApplicationExpired", 1);
            public static final Reason NotEligible = new Reason("NotEligible", 2);
            public static final Reason IdDocumentExpired = new Reason("IdDocumentExpired", 3);
            public static final Reason Generic = new Reason("Generic", 4);

            private static final /* synthetic */ Reason[] $values() {
                return new Reason[]{AmlRequired, ApplicationExpired, NotEligible, IdDocumentExpired, Generic};
            }

            public static EnumEntries<Reason> getEntries() {
                return $ENTRIES;
            }

            public static Reason valueOf(String str) {
                return (Reason) Enum.valueOf(Reason.class, str);
            }

            public static Reason[] values() {
                return (Reason[]) $VALUES.clone();
            }

            private Reason(String str, int i) {
            }

            static {
                Reason[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to(LifeInsurancePortfolioApplicationRoute.ERROR_REASON, this.reason));
        }
    }

    /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$DocumentUpdateSubmitted;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "<init>", "()V", "parentRoute", "Lcom/moneyfarm/navigation/routing/RouteById;", "getParentRoute", "()Lcom/moneyfarm/navigation/routing/RouteById;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class DocumentUpdateSubmitted extends LifeInsurancePortfolioApplicationRoute {
        public static final int $stable = 0;
        public static final DocumentUpdateSubmitted INSTANCE = new DocumentUpdateSubmitted();

        private DocumentUpdateSubmitted() {
            super(R.id.lifeInsuranceDocumentUpdateSubmittedFragment, null);
        }

        @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute
        public RouteById getParentRoute() {
            return LifeInsurancePortfolioApplicationRoute.rootRoute;
        }
    }

    /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \n2\u00020\u0001:\u0004\n\u000b\f\rB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0005\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "id", "", "<init>", "(I)V", "parentRoute", "Lcom/moneyfarm/navigation/routing/RouteById;", "getParentRoute", "()Lcom/moneyfarm/navigation/routing/RouteById;", "Companion", "Form", "Confirm", "Filled", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Proposal$PortfolioPreview;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire$Companion;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire$Confirm;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire$Filled;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire$Form;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class Questionnaire extends LifeInsurancePortfolioApplicationRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        public /* synthetic */ Questionnaire(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }

        private Questionnaire(int i) {
            super(i, null);
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire$Companion;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion extends Questionnaire {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
                super(R.id.life_insurance_application_questionnaire_flow, null);
            }
        }

        @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute
        public RouteById getParentRoute() {
            return INSTANCE;
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire$Form;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Form extends Questionnaire {
            public static final int $stable = 0;
            public static final Form INSTANCE = new Form();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Form)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -706483617;
            }

            public String toString() {
                return "Form";
            }

            private Form() {
                super(R.id.lifeInsuranceQuestionnaireFormFragment, null);
            }
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire$Confirm;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire;", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "", "<init>", "(Ljava/lang/String;)V", "getLifeInsuranceId", "()Ljava/lang/String;", "getBundle", "Landroid/os/Bundle;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Confirm extends Questionnaire {
            public static final int $stable = 0;
            private final String lifeInsuranceId;

            public static /* synthetic */ Confirm copy$default(Confirm confirm, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = confirm.lifeInsuranceId;
                }
                return confirm.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLifeInsuranceId() {
                return this.lifeInsuranceId;
            }

            public final Confirm copy(String lifeInsuranceId) {
                Intrinsics.checkNotNullParameter(lifeInsuranceId, "lifeInsuranceId");
                return new Confirm(lifeInsuranceId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Confirm) && Intrinsics.areEqual(this.lifeInsuranceId, ((Confirm) other).lifeInsuranceId);
            }

            public int hashCode() {
                return this.lifeInsuranceId.hashCode();
            }

            public String toString() {
                return "Confirm(lifeInsuranceId=" + this.lifeInsuranceId + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Confirm(String lifeInsuranceId) {
                super(R.id.lifeInsuranceQuestionnaireConfirmFragment, null);
                Intrinsics.checkNotNullParameter(lifeInsuranceId, "lifeInsuranceId");
                this.lifeInsuranceId = lifeInsuranceId;
            }

            public final String getLifeInsuranceId() {
                return this.lifeInsuranceId;
            }

            @Override // com.moneyfarm.navigation.routing.RouteById
            public Bundle getBundle() {
                return BundleKt.bundleOf(TuplesKt.to(LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, this.lifeInsuranceId));
            }
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire$Filled;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Filled extends Questionnaire {
            public static final int $stable = 0;
            public static final Filled INSTANCE = new Filled();

            private Filled() {
                super(R.id.lifeInsuranceQuestionnaireFilledFragment, null);
            }
        }
    }

    /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \n2\u00020\u0001:\u0002\n\u000bB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0001\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Proposal;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "id", "", "<init>", "(I)V", "parentRoute", "Lcom/moneyfarm/navigation/routing/RouteById;", "getParentRoute", "()Lcom/moneyfarm/navigation/routing/RouteById;", "Companion", "PortfolioPreview", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Proposal$Companion;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class Proposal extends LifeInsurancePortfolioApplicationRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        public /* synthetic */ Proposal(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }

        private Proposal(int i) {
            super(i, null);
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Proposal$Companion;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Proposal;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion extends Proposal {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
                super(R.id.life_insurance_application_proposal_flow, null);
            }
        }

        @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute
        public RouteById getParentRoute() {
            return INSTANCE;
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Proposal$PortfolioPreview;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Questionnaire;", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "", "<init>", "(Ljava/lang/String;)V", "getLifeInsuranceId", "()Ljava/lang/String;", "getBundle", "Landroid/os/Bundle;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class PortfolioPreview extends Questionnaire {
            public static final int $stable = 0;
            private final String lifeInsuranceId;

            public static /* synthetic */ PortfolioPreview copy$default(PortfolioPreview portfolioPreview, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = portfolioPreview.lifeInsuranceId;
                }
                return portfolioPreview.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLifeInsuranceId() {
                return this.lifeInsuranceId;
            }

            public final PortfolioPreview copy(String lifeInsuranceId) {
                Intrinsics.checkNotNullParameter(lifeInsuranceId, "lifeInsuranceId");
                return new PortfolioPreview(lifeInsuranceId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PortfolioPreview) && Intrinsics.areEqual(this.lifeInsuranceId, ((PortfolioPreview) other).lifeInsuranceId);
            }

            public int hashCode() {
                return this.lifeInsuranceId.hashCode();
            }

            public String toString() {
                return "PortfolioPreview(lifeInsuranceId=" + this.lifeInsuranceId + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PortfolioPreview(String lifeInsuranceId) {
                super(R.id.lifeInsurancePortfolioPreviewFragment, null);
                Intrinsics.checkNotNullParameter(lifeInsuranceId, "lifeInsuranceId");
                this.lifeInsuranceId = lifeInsuranceId;
            }

            public final String getLifeInsuranceId() {
                return this.lifeInsuranceId;
            }

            @Override // com.moneyfarm.navigation.routing.RouteById
            public Bundle getBundle() {
                return BundleKt.bundleOf(TuplesKt.to(LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, this.lifeInsuranceId));
            }
        }
    }

    /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \n2\u00020\u0001:\u0006\n\u000b\f\r\u000e\u000fB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0006\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "id", "", "<init>", "(I)V", "parentRoute", "Lcom/moneyfarm/navigation/routing/RouteById;", "getParentRoute", "()Lcom/moneyfarm/navigation/routing/RouteById;", "Companion", "Consent", "SignBrokerageMandate", "Sign", "Confirm", "Signed", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract$Companion;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract$Confirm;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract$Consent;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract$Sign;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract$SignBrokerageMandate;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract$Signed;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class Contract extends LifeInsurancePortfolioApplicationRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        public /* synthetic */ Contract(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }

        private Contract(int i) {
            super(i, null);
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract$Companion;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion extends Contract {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
                super(R.id.life_insurance_application_contract_flow, null);
            }
        }

        @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute
        public RouteById getParentRoute() {
            return INSTANCE;
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract$Consent;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract;", "entity", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLegalRequirementsEntity;", "brokerageMandateSigned", "", "<init>", "(Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLegalRequirementsEntity;Z)V", "getEntity", "()Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLegalRequirementsEntity;", "getBrokerageMandateSigned", "()Z", "getBundle", "Landroid/os/Bundle;", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Consent extends Contract {
            public static final int $stable = 8;
            private final boolean brokerageMandateSigned;
            private final LifeInsuranceLegalRequirementsEntity entity;

            public static /* synthetic */ Consent copy$default(Consent consent, LifeInsuranceLegalRequirementsEntity lifeInsuranceLegalRequirementsEntity, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    lifeInsuranceLegalRequirementsEntity = consent.entity;
                }
                if ((i & 2) != 0) {
                    z = consent.brokerageMandateSigned;
                }
                return consent.copy(lifeInsuranceLegalRequirementsEntity, z);
            }

            /* renamed from: component1, reason: from getter */
            public final LifeInsuranceLegalRequirementsEntity getEntity() {
                return this.entity;
            }

            /* renamed from: component2, reason: from getter */
            public final boolean getBrokerageMandateSigned() {
                return this.brokerageMandateSigned;
            }

            public final Consent copy(LifeInsuranceLegalRequirementsEntity entity, boolean brokerageMandateSigned) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                return new Consent(entity, brokerageMandateSigned);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Consent)) {
                    return false;
                }
                Consent consent = (Consent) other;
                return Intrinsics.areEqual(this.entity, consent.entity) && this.brokerageMandateSigned == consent.brokerageMandateSigned;
            }

            public int hashCode() {
                return (this.entity.hashCode() * 31) + Boolean.hashCode(this.brokerageMandateSigned);
            }

            public String toString() {
                return "Consent(entity=" + this.entity + ", brokerageMandateSigned=" + this.brokerageMandateSigned + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Consent(LifeInsuranceLegalRequirementsEntity entity, boolean z) {
                super(R.id.lifeInsuranceContractConsentFragment, null);
                Intrinsics.checkNotNullParameter(entity, "entity");
                this.entity = entity;
                this.brokerageMandateSigned = z;
            }

            public final boolean getBrokerageMandateSigned() {
                return this.brokerageMandateSigned;
            }

            public final LifeInsuranceLegalRequirementsEntity getEntity() {
                return this.entity;
            }

            @Override // com.moneyfarm.navigation.routing.RouteById
            public Bundle getBundle() {
                return BundleKt.bundleOf(TuplesKt.to(LifeInsurancePortfolioApplicationRoute.BIOMETRIC_DATA_USAGE_AGREEMENT, Boolean.valueOf(this.entity.getBiometricDataUsageAgreement())), TuplesKt.to(LifeInsurancePortfolioApplicationRoute.TERMS_AND_CONDITIONS_AGREEMENT, Boolean.valueOf(this.entity.getTermsAndConditionsAgreement())), TuplesKt.to(LifeInsurancePortfolioApplicationRoute.BROKERAGE_MANDATE_SIGNED, Boolean.valueOf(this.brokerageMandateSigned)));
            }
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract$SignBrokerageMandate;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class SignBrokerageMandate extends Contract {
            public static final int $stable = 0;
            public static final SignBrokerageMandate INSTANCE = new SignBrokerageMandate();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SignBrokerageMandate)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1010396181;
            }

            public String toString() {
                return "SignBrokerageMandate";
            }

            private SignBrokerageMandate() {
                super(R.id.lifeInsuranceSignBrokerageMandateFragment, null);
            }
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nHÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract$Sign;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract;", "<init>", "()V", "popBackStack", "", "getPopBackStack", "()Z", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Sign extends Contract {
            public static final int $stable = 0;
            public static final Sign INSTANCE = new Sign();
            private static final boolean popBackStack = true;

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Sign)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1236968663;
            }

            public String toString() {
                return "Sign";
            }

            private Sign() {
                super(R.id.lifeInsuranceContractSignFragment, null);
            }

            @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute
            public boolean getPopBackStack() {
                return popBackStack;
            }
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract$Confirm;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract;", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "", "<init>", "(Ljava/lang/String;)V", "getLifeInsuranceId", "()Ljava/lang/String;", "getBundle", "Landroid/os/Bundle;", "popBackStack", "", "getPopBackStack", "()Z", "component1", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Confirm extends Contract {
            public static final int $stable = 0;
            private final String lifeInsuranceId;
            private final boolean popBackStack;

            public static /* synthetic */ Confirm copy$default(Confirm confirm, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = confirm.lifeInsuranceId;
                }
                return confirm.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLifeInsuranceId() {
                return this.lifeInsuranceId;
            }

            public final Confirm copy(String lifeInsuranceId) {
                Intrinsics.checkNotNullParameter(lifeInsuranceId, "lifeInsuranceId");
                return new Confirm(lifeInsuranceId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Confirm) && Intrinsics.areEqual(this.lifeInsuranceId, ((Confirm) other).lifeInsuranceId);
            }

            public int hashCode() {
                return this.lifeInsuranceId.hashCode();
            }

            public String toString() {
                return "Confirm(lifeInsuranceId=" + this.lifeInsuranceId + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Confirm(String lifeInsuranceId) {
                super(R.id.lifeInsuranceContractConfirmFragment, null);
                Intrinsics.checkNotNullParameter(lifeInsuranceId, "lifeInsuranceId");
                this.lifeInsuranceId = lifeInsuranceId;
                this.popBackStack = true;
            }

            public final String getLifeInsuranceId() {
                return this.lifeInsuranceId;
            }

            @Override // com.moneyfarm.navigation.routing.RouteById
            public Bundle getBundle() {
                return BundleKt.bundleOf(TuplesKt.to(LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, this.lifeInsuranceId));
            }

            @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute
            public boolean getPopBackStack() {
                return this.popBackStack;
            }
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract$Signed;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Contract;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Signed extends Contract {
            public static final int $stable = 0;
            public static final Signed INSTANCE = new Signed();

            private Signed() {
                super(R.id.lifeInsuranceContractSignedFragment, null);
            }
        }
    }

    /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \n2\u00020\u0001:\u0003\n\u000b\fB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Funding;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "id", "", "<init>", "(I)V", "parentRoute", "Lcom/moneyfarm/navigation/routing/RouteById;", "getParentRoute", "()Lcom/moneyfarm/navigation/routing/RouteById;", "Companion", "AddFunds", "FundsAdded", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Funding$AddFunds;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Funding$Companion;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Funding$FundsAdded;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static abstract class Funding extends LifeInsurancePortfolioApplicationRoute {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        public /* synthetic */ Funding(int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(i);
        }

        private Funding(int i) {
            super(i, null);
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Funding$Companion;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Funding;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion extends Funding {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
                super(R.id.life_insurance_application_funding_flow, null);
            }
        }

        @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute
        public RouteById getParentRoute() {
            return INSTANCE;
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Funding$AddFunds;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Funding;", LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, "", "bankTransferAmount", "Ljava/math/BigDecimal;", "<init>", "(Ljava/lang/String;Ljava/math/BigDecimal;)V", "getLifeInsuranceId", "()Ljava/lang/String;", "getBankTransferAmount", "()Ljava/math/BigDecimal;", "getBundle", "Landroid/os/Bundle;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class AddFunds extends Funding {
            public static final int $stable = 8;
            private final BigDecimal bankTransferAmount;
            private final String lifeInsuranceId;

            public static /* synthetic */ AddFunds copy$default(AddFunds addFunds, String str, BigDecimal bigDecimal, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = addFunds.lifeInsuranceId;
                }
                if ((i & 2) != 0) {
                    bigDecimal = addFunds.bankTransferAmount;
                }
                return addFunds.copy(str, bigDecimal);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLifeInsuranceId() {
                return this.lifeInsuranceId;
            }

            /* renamed from: component2, reason: from getter */
            public final BigDecimal getBankTransferAmount() {
                return this.bankTransferAmount;
            }

            public final AddFunds copy(String lifeInsuranceId, BigDecimal bankTransferAmount) {
                Intrinsics.checkNotNullParameter(lifeInsuranceId, "lifeInsuranceId");
                Intrinsics.checkNotNullParameter(bankTransferAmount, "bankTransferAmount");
                return new AddFunds(lifeInsuranceId, bankTransferAmount);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof AddFunds)) {
                    return false;
                }
                AddFunds addFunds = (AddFunds) other;
                return Intrinsics.areEqual(this.lifeInsuranceId, addFunds.lifeInsuranceId) && Intrinsics.areEqual(this.bankTransferAmount, addFunds.bankTransferAmount);
            }

            public int hashCode() {
                return (this.lifeInsuranceId.hashCode() * 31) + this.bankTransferAmount.hashCode();
            }

            public String toString() {
                return "AddFunds(lifeInsuranceId=" + this.lifeInsuranceId + ", bankTransferAmount=" + this.bankTransferAmount + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AddFunds(String lifeInsuranceId, BigDecimal bankTransferAmount) {
                super(R.id.lifeInsuranceAddFundsFragment, null);
                Intrinsics.checkNotNullParameter(lifeInsuranceId, "lifeInsuranceId");
                Intrinsics.checkNotNullParameter(bankTransferAmount, "bankTransferAmount");
                this.lifeInsuranceId = lifeInsuranceId;
                this.bankTransferAmount = bankTransferAmount;
            }

            public final BigDecimal getBankTransferAmount() {
                return this.bankTransferAmount;
            }

            public final String getLifeInsuranceId() {
                return this.lifeInsuranceId;
            }

            @Override // com.moneyfarm.navigation.routing.RouteById
            public Bundle getBundle() {
                return BundleKt.bundleOf(TuplesKt.to(LifeInsurancePortfolioApplicationRoute.LIFE_INSURANCE_ID, this.lifeInsuranceId), TuplesKt.to(LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, this.bankTransferAmount));
            }
        }

        /* compiled from: LifeInsurancePortfolioApplicationRoute.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Funding$FundsAdded;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute$Funding;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class FundsAdded extends Funding {
            public static final int $stable = 0;
            public static final FundsAdded INSTANCE = new FundsAdded();

            private FundsAdded() {
                super(R.id.lifeInsuranceFundsAddedFragment, null);
            }
        }
    }
}
