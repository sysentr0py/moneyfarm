package com.moneyfarm.sections.thematics;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.models.Theme;
import com.moneyfarm.sections.thematics.models.ThemeType;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThemeDetailsViewModel.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u0015\u001a\u00020\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0017J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0006J\u000e\u0010\u001b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010!\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\nJ\u0017\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010#\u001a\u00020\nH\u0007¢\u0006\u0002\u0010$J\u000e\u0010%\u001a\u00020\n2\u0006\u0010#\u001a\u00020\nJ\u000e\u0010&\u001a\u00020\n2\u0006\u0010#\u001a\u00020\nJ\u000e\u0010'\u001a\u00020\n2\u0006\u0010#\u001a\u00020\nJ\u000e\u0010(\u001a\u00020\n2\u0006\u0010#\u001a\u00020\nJ\u0016\u0010)\u001a\u00020*2\u0006\u0010#\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u0006J\f\u0010,\u001a\u00020-*\u00020\nH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R!\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\n0\u001dj\b\u0012\u0004\u0012\u00020\n`\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006/"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThemeDetailsViewModel;", "Lcom/moneyfarm/MfViewModel;", "<init>", "()V", "scrollPositions", "", "", "setScrollPosition", "", "themeID", "", "scrollY", "getScrollPosition", "themePageLiveData", "Landroidx/lifecycle/MutableLiveData;", "getThemePageLiveData", "()Landroidx/lifecycle/MutableLiveData;", "availableThemes", "Lcom/moneyfarm/sections/thematics/models/Theme;", "getAvailableThemes", "()Ljava/util/List;", "createAvailableThemes", "ids", "", "isThemeESG", "", "position", "getThemePosition", "addedThemes", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getAddedThemes", "()Ljava/util/ArrayList;", "isThemeAdded", "getThemeIllustration", "id", "(Ljava/lang/String;)Ljava/lang/Integer;", "getThemeTitle", "getThemeTopics", "getThemeShortDescription", "getThemeDescription", "getThemePerformance", "Lcom/moneyfarm/sections/thematics/ThemeDetailsViewModel$ThemePerformance;", "year", "toDoubleOrZero", "", "ThemePerformance", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThemeDetailsViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final List<Integer> scrollPositions = new ArrayList();
    private final MutableLiveData<String> themePageLiveData = new MutableLiveData<>(null);
    private final List<Theme> availableThemes = new ArrayList();
    private final ArrayList<String> addedThemes = new ArrayList<>();

    /* compiled from: ThemeDetailsViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ThemeType.values().length];
            try {
                iArr[ThemeType.CRYPTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ThemeType.MULTITREND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ThemeType.SOCIAL_AND_DEMOGRAPHIC_SHIFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ThemeType.SUSTAINABILITY_AND_ENVIRONMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ThemeType.TECHNOLOGY_AND_INNOVATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: ThemeDetailsViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/thematics/ThemeDetailsViewModel$ThemePerformance;", "", "returnPercentage", "", "msciReturnLabel", "", "riskPercentage", "msciRiskLabel", "<init>", "(DLjava/lang/String;DLjava/lang/String;)V", "getReturnPercentage", "()D", "getMsciReturnLabel", "()Ljava/lang/String;", "getRiskPercentage", "getMsciRiskLabel", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ThemePerformance {
        public static final int $stable = 0;
        private final String msciReturnLabel;
        private final String msciRiskLabel;
        private final double returnPercentage;
        private final double riskPercentage;

        public static /* synthetic */ ThemePerformance copy$default(ThemePerformance themePerformance, double d, String str, double d2, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                d = themePerformance.returnPercentage;
            }
            double d3 = d;
            if ((i & 2) != 0) {
                str = themePerformance.msciReturnLabel;
            }
            String str3 = str;
            if ((i & 4) != 0) {
                d2 = themePerformance.riskPercentage;
            }
            double d4 = d2;
            if ((i & 8) != 0) {
                str2 = themePerformance.msciRiskLabel;
            }
            return themePerformance.copy(d3, str3, d4, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final double getReturnPercentage() {
            return this.returnPercentage;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMsciReturnLabel() {
            return this.msciReturnLabel;
        }

        /* renamed from: component3, reason: from getter */
        public final double getRiskPercentage() {
            return this.riskPercentage;
        }

        /* renamed from: component4, reason: from getter */
        public final String getMsciRiskLabel() {
            return this.msciRiskLabel;
        }

        public final ThemePerformance copy(double returnPercentage, String msciReturnLabel, double riskPercentage, String msciRiskLabel) {
            Intrinsics.checkNotNullParameter(msciReturnLabel, "msciReturnLabel");
            Intrinsics.checkNotNullParameter(msciRiskLabel, "msciRiskLabel");
            return new ThemePerformance(returnPercentage, msciReturnLabel, riskPercentage, msciRiskLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ThemePerformance)) {
                return false;
            }
            ThemePerformance themePerformance = (ThemePerformance) other;
            return Double.compare(this.returnPercentage, themePerformance.returnPercentage) == 0 && Intrinsics.areEqual(this.msciReturnLabel, themePerformance.msciReturnLabel) && Double.compare(this.riskPercentage, themePerformance.riskPercentage) == 0 && Intrinsics.areEqual(this.msciRiskLabel, themePerformance.msciRiskLabel);
        }

        public int hashCode() {
            return (((((Double.hashCode(this.returnPercentage) * 31) + this.msciReturnLabel.hashCode()) * 31) + Double.hashCode(this.riskPercentage)) * 31) + this.msciRiskLabel.hashCode();
        }

        public String toString() {
            return "ThemePerformance(returnPercentage=" + this.returnPercentage + ", msciReturnLabel=" + this.msciReturnLabel + ", riskPercentage=" + this.riskPercentage + ", msciRiskLabel=" + this.msciRiskLabel + ")";
        }

        public ThemePerformance(double d, String msciReturnLabel, double d2, String msciRiskLabel) {
            Intrinsics.checkNotNullParameter(msciReturnLabel, "msciReturnLabel");
            Intrinsics.checkNotNullParameter(msciRiskLabel, "msciRiskLabel");
            this.returnPercentage = d;
            this.msciReturnLabel = msciReturnLabel;
            this.riskPercentage = d2;
            this.msciRiskLabel = msciRiskLabel;
        }

        public final String getMsciReturnLabel() {
            return this.msciReturnLabel;
        }

        public final String getMsciRiskLabel() {
            return this.msciRiskLabel;
        }

        public final double getReturnPercentage() {
            return this.returnPercentage;
        }

        public final double getRiskPercentage() {
            return this.riskPercentage;
        }
    }

    public final void setScrollPosition(String themeID, int scrollY) {
        Intrinsics.checkNotNullParameter(themeID, "themeID");
        this.scrollPositions.set(getThemePosition(themeID), Integer.valueOf(scrollY));
    }

    public final int getScrollPosition(String themeID) {
        Intrinsics.checkNotNullParameter(themeID, "themeID");
        return this.scrollPositions.get(getThemePosition(themeID)).intValue();
    }

    public final MutableLiveData<String> getThemePageLiveData() {
        return this.themePageLiveData;
    }

    public final List<Theme> getAvailableThemes() {
        return this.availableThemes;
    }

    public final void createAvailableThemes(List<Theme> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.availableThemes.clear();
        Iterator<T> it = ids.iterator();
        while (it.hasNext()) {
            this.availableThemes.add((Theme) it.next());
            this.scrollPositions.add(0);
        }
        this.themePageLiveData.setValue(this.availableThemes.get(0).getId());
    }

    public final boolean isThemeESG(int position) {
        return this.availableThemes.get(position).isESG();
    }

    public final int getThemePosition(String themeID) {
        Intrinsics.checkNotNullParameter(themeID, "themeID");
        List<Theme> list = this.availableThemes;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Theme) it.next()).getId());
        }
        return arrayList.indexOf(themeID);
    }

    public final ArrayList<String> getAddedThemes() {
        return this.addedThemes;
    }

    public final boolean isThemeAdded(String themeID) {
        Intrinsics.checkNotNullParameter(themeID, "themeID");
        return this.addedThemes.contains(themeID);
    }

    public final Integer getThemeIllustration(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        ThemeType fromId = ThemeType.INSTANCE.fromId(id);
        int i = fromId == null ? -1 : WhenMappings.$EnumSwitchMapping$0[fromId.ordinal()];
        if (i == -1) {
            return null;
        }
        if (i == 1) {
            return Integer.valueOf(R.drawable.illustration_theme_details_crypto);
        }
        if (i == 2) {
            return Integer.valueOf(R.drawable.illustration_theme_details_multitrend);
        }
        if (i == 3) {
            return Integer.valueOf(R.drawable.illustration_theme_details_social);
        }
        if (i == 4) {
            return Integer.valueOf(R.drawable.illustration_theme_details_sustainability);
        }
        if (i != 5) {
            throw new NoWhenBranchMatchedException();
        }
        return Integer.valueOf(R.drawable.illustration_theme_details_tech);
    }

    public final String getThemeTitle(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return MfS.INSTANCE.smithers("thematics.theme." + id + ".name", new MfSParam[0]);
    }

    public final String getThemeTopics(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return MfS.INSTANCE.smithers("thematics.theme." + id + ".topics.markdown", new MfSParam[0]);
    }

    public final String getThemeShortDescription(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return MfS.INSTANCE.smithers("thematics.theme." + id + ".description.short", new MfSParam[0]);
    }

    public final String getThemeDescription(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return MfS.INSTANCE.smithers("thematics.theme." + id + ".description", new MfSParam[0]);
    }

    public final ThemePerformance getThemePerformance(String id, int year) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (year == 1) {
            return new ThemePerformance(toDoubleOrZero(MfS.INSTANCE.smithers("thematics.pastPerformances.period.year1.performance." + id, new MfSParam[0])), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17458getThematicsPastPerformancesPeriodYear1PerformanceMsciJxLJQgU(), new MfSParam[0]), toDoubleOrZero(MfS.INSTANCE.smithers("thematics.pastPerformances.period.year1.risk." + id, new MfSParam[0])), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17459getThematicsPastPerformancesPeriodYear1RiskMsciJxLJQgU(), new MfSParam[0]));
        }
        if (year == 3) {
            return new ThemePerformance(toDoubleOrZero(MfS.INSTANCE.smithers("thematics.pastPerformances.period.year3.performance." + id, new MfSParam[0])), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17461getThematicsPastPerformancesPeriodYear3PerformanceMsciJxLJQgU(), new MfSParam[0]), toDoubleOrZero(MfS.INSTANCE.smithers("thematics.pastPerformances.period.year3.risk." + id, new MfSParam[0])), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17462getThematicsPastPerformancesPeriodYear3RiskMsciJxLJQgU(), new MfSParam[0]));
        }
        throw new IllegalArgumentException("No performance available for " + year + " year");
    }

    private final double toDoubleOrZero(String str) {
        try {
            return Double.parseDouble(str);
        } catch (Exception unused) {
            return 0.0d;
        }
    }
}
