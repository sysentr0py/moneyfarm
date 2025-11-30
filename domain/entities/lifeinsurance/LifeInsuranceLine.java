package com.moneyfarm.domain.entities.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: LifeInsuranceLine.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u000e2\u00020\u0001:\u0003\f\r\u000eR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005\u0082\u0001\u0002\u000f\u0010¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine;", "", "cnpManagedWeight", "", "getCnpManagedWeight", "()F", "modelPortfolioId", "", "getModelPortfolioId", "()Ljava/lang/String;", "unitLinkedWeight", "getUnitLinkedWeight", "FirstBranch", "MultiBranch", "Companion", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$FirstBranch;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface LifeInsuranceLine {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    float getCnpManagedWeight();

    String getModelPortfolioId();

    /* compiled from: LifeInsuranceLine.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static float getUnitLinkedWeight(LifeInsuranceLine lifeInsuranceLine) {
            return LifeInsuranceLine.super.getUnitLinkedWeight();
        }
    }

    default float getUnitLinkedWeight() {
        return 1.0f - getCnpManagedWeight();
    }

    /* compiled from: LifeInsuranceLine.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\tHÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\tX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$FirstBranch;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine;", "<init>", "()V", "cnpManagedWeight", "", "getCnpManagedWeight", "()F", "modelPortfolioId", "", "getModelPortfolioId", "()Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class FirstBranch implements LifeInsuranceLine {
        public static final FirstBranch INSTANCE = new FirstBranch();
        private static final float cnpManagedWeight = 1.0f;
        private static final String modelPortfolioId = "moneyfarm-it-r1-c1-life-insurance-ramoprimo";

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FirstBranch)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 386755230;
        }

        public String toString() {
            return "FirstBranch";
        }

        private FirstBranch() {
        }

        @Override // com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine
        public float getUnitLinkedWeight() {
            return super.getUnitLinkedWeight();
        }

        @Override // com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine
        public float getCnpManagedWeight() {
            return cnpManagedWeight;
        }

        @Override // com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine
        public String getModelPortfolioId() {
            return modelPortfolioId;
        }
    }

    /* compiled from: LifeInsuranceLine.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 \u00132\u00020\u0001:\u0006\u000e\u000f\u0010\u0011\u0012\u0013B!\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f\u0082\u0001\u0005\u0014\u0015\u0016\u0017\u0018¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine;", "cnpManagedWeight", "", "modelPortfolioId", "", "unitLinkedLineName", "<init>", "(FLjava/lang/String;Ljava/lang/String;)V", "getCnpManagedWeight", "()F", "getModelPortfolioId", "()Ljava/lang/String;", "getUnitLinkedLineName", "LineA", "LineB", "LineC", "LineD", "LineE", "Companion", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch$LineA;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch$LineB;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch$LineC;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch$LineD;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch$LineE;", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class MultiBranch implements LifeInsuranceLine {

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final float cnpManagedWeight;
        private final String modelPortfolioId;
        private final String unitLinkedLineName;

        public /* synthetic */ MultiBranch(float f, String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
            this(f, str, str2);
        }

        /* compiled from: LifeInsuranceLine.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch$LineA;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class LineA extends MultiBranch {
            public static final LineA INSTANCE = new LineA();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LineA)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1969308774;
            }

            public String toString() {
                return "LineA";
            }

            private LineA() {
                super(0.5f, "moneyfarm-it-r1-c1-life-insurance-multiramo", "P2", null);
            }
        }

        private MultiBranch(float f, String str, String str2) {
            this.cnpManagedWeight = f;
            this.modelPortfolioId = str;
            this.unitLinkedLineName = str2;
        }

        @Override // com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine
        public float getCnpManagedWeight() {
            return this.cnpManagedWeight;
        }

        @Override // com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine
        public String getModelPortfolioId() {
            return this.modelPortfolioId;
        }

        public final String getUnitLinkedLineName() {
            return this.unitLinkedLineName;
        }

        @Override // com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLine
        public float getUnitLinkedWeight() {
            return super.getUnitLinkedWeight();
        }

        /* compiled from: LifeInsuranceLine.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch$LineB;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class LineB extends MultiBranch {
            public static final LineB INSTANCE = new LineB();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LineB)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1969308775;
            }

            public String toString() {
                return "LineB";
            }

            private LineB() {
                super(0.5f, "moneyfarm-it-r3-c1-life-insurance-multiramo", "P5", null);
            }
        }

        /* compiled from: LifeInsuranceLine.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch$LineC;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class LineC extends MultiBranch {
            public static final LineC INSTANCE = new LineC();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LineC)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1969308776;
            }

            public String toString() {
                return "LineC";
            }

            private LineC() {
                super(0.4f, "moneyfarm-it-r4-c1-life-insurance-multiramo", "P6", null);
            }
        }

        /* compiled from: LifeInsuranceLine.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch$LineD;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class LineD extends MultiBranch {
            public static final LineD INSTANCE = new LineD();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LineD)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1969308777;
            }

            public String toString() {
                return "LineD";
            }

            private LineD() {
                super(0.3f, "moneyfarm-it-r5-c1-life-insurance-multiramo", "P7", null);
            }
        }

        /* compiled from: LifeInsuranceLine.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch$LineE;", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class LineE extends MultiBranch {
            public static final LineE INSTANCE = new LineE();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof LineE)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1969308778;
            }

            public String toString() {
                return "LineE";
            }

            private LineE() {
                super(0.2f, "moneyfarm-it-r7-c1-life-insurance-multiramo", "P8", null);
            }
        }

        /* compiled from: LifeInsuranceLine.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$MultiBranch$Companion;", "", "<init>", "()V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }
    }

    /* compiled from: LifeInsuranceLine.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLine$Companion;", "", "<init>", "()V", "domain_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }
}
