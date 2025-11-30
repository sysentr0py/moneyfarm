package com.moneyfarm.sections.instrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.trading.TradingRecurringOrderEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.composable.atoms.InfoBoxItemModel;
import com.moneyfarm.sections.instrument.composable.atoms.SegmentedInformationModel;
import com.moneyfarm.sections.instrument.model.HistoriesUIModel;
import com.moneyfarm.sections.instrument.model.InstrumentInsight;
import com.moneyfarm.sections.instrument.model.InstrumentInsightType;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.activity.InstrumentTradingActivity;
import com.moneyfarm.ui.common.PerformanceLinearChartView;
import com.moneyfarm.ui.models.NotificationUiModel;
import com.moneyfarm.ui.models.TimeFrame;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.SentryLogEvent;
import io.sentry.protocol.Device;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SectionInstrumentDetail.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0016\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0082\u0001\u0016\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-¨\u0006.À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "", "Header", "Performance", "ButtonsSection", "PerformanceChart", "Alert", "About", "YourInvestment", "Overview", "Details", "CorporateActionsCalendar", "DataSource", "CertificateFeatures", "CertificateInfo", "CertificateStats", "CertificateCosts", "Kiid", "CertificateProductBrochure", "Fees", "SSRI", "InstrumentContent", "ActiveRecurringPlan", "PotentialRecurringPlan", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$About;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$ActiveRecurringPlan;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Alert;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$ButtonsSection;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateCosts;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateFeatures;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateInfo;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateProductBrochure;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateStats;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CorporateActionsCalendar;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$DataSource;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Details;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Fees;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Header;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$InstrumentContent;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Kiid;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Overview;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$PerformanceChart;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$PotentialRecurringPlan;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$SSRI;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$YourInvestment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public interface SectionInstrumentDetail {

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020\bHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Header;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "title", "", "sector", "isin", "logoUrl", "placeholderRes", "", "textToCopy", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getSector", "getIsin", "getLogoUrl", "getPlaceholderRes", "()I", "getTextToCopy", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Header implements SectionInstrumentDetail {
        public static final int $stable = 0;
        private final String isin;
        private final String logoUrl;
        private final int placeholderRes;
        private final String sector;
        private final String textToCopy;
        private final String title;

        public static /* synthetic */ Header copy$default(Header header, String str, String str2, String str3, String str4, int i, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = header.title;
            }
            if ((i2 & 2) != 0) {
                str2 = header.sector;
            }
            if ((i2 & 4) != 0) {
                str3 = header.isin;
            }
            if ((i2 & 8) != 0) {
                str4 = header.logoUrl;
            }
            if ((i2 & 16) != 0) {
                i = header.placeholderRes;
            }
            if ((i2 & 32) != 0) {
                str5 = header.textToCopy;
            }
            int i3 = i;
            String str6 = str5;
            return header.copy(str, str2, str3, str4, i3, str6);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getSector() {
            return this.sector;
        }

        /* renamed from: component3, reason: from getter */
        public final String getIsin() {
            return this.isin;
        }

        /* renamed from: component4, reason: from getter */
        public final String getLogoUrl() {
            return this.logoUrl;
        }

        /* renamed from: component5, reason: from getter */
        public final int getPlaceholderRes() {
            return this.placeholderRes;
        }

        /* renamed from: component6, reason: from getter */
        public final String getTextToCopy() {
            return this.textToCopy;
        }

        public final Header copy(String title, String sector, String isin, String logoUrl, int placeholderRes, String textToCopy) {
            return new Header(title, sector, isin, logoUrl, placeholderRes, textToCopy);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.areEqual(this.title, header.title) && Intrinsics.areEqual(this.sector, header.sector) && Intrinsics.areEqual(this.isin, header.isin) && Intrinsics.areEqual(this.logoUrl, header.logoUrl) && this.placeholderRes == header.placeholderRes && Intrinsics.areEqual(this.textToCopy, header.textToCopy);
        }

        public int hashCode() {
            String str = this.title;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.sector;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.isin;
            int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.logoUrl;
            int hashCode4 = (((hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Integer.hashCode(this.placeholderRes)) * 31;
            String str5 = this.textToCopy;
            return hashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        public String toString() {
            return "Header(title=" + this.title + ", sector=" + this.sector + ", isin=" + this.isin + ", logoUrl=" + this.logoUrl + ", placeholderRes=" + this.placeholderRes + ", textToCopy=" + this.textToCopy + ")";
        }

        public Header(String str, String str2, String str3, String str4, int i, String str5) {
            this.title = str;
            this.sector = str2;
            this.isin = str3;
            this.logoUrl = str4;
            this.placeholderRes = i;
            this.textToCopy = str5;
        }

        public final String getIsin() {
            return this.isin;
        }

        public final String getLogoUrl() {
            return this.logoUrl;
        }

        public final int getPlaceholderRes() {
            return this.placeholderRes;
        }

        public final String getSector() {
            return this.sector;
        }

        public final String getTextToCopy() {
            return this.textToCopy;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u00010BU\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\r0\fHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u000fHÆ\u0003Je\u0010'\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\u0010\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00061"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "list", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "stockDetailUIModel", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "detailedInstrumentEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "chartAlert", "Lcom/moneyfarm/ui/models/NotificationUiModel;", "chartSupportedButtons", "", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button;", "timeFrame", "Lcom/moneyfarm/ui/models/TimeFrame;", "defaultTimeFrame", "<init>", "(Ljava/util/List;Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Lcom/moneyfarm/ui/models/NotificationUiModel;Ljava/util/Set;Ljava/util/List;Lcom/moneyfarm/ui/models/TimeFrame;)V", "getList", "()Ljava/util/List;", "getStockDetailUIModel", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getDetailedInstrumentEntity", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "getChartAlert", "()Lcom/moneyfarm/ui/models/NotificationUiModel;", "getChartSupportedButtons", "()Ljava/util/Set;", "getTimeFrame", "getDefaultTimeFrame", "()Lcom/moneyfarm/ui/models/TimeFrame;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "Button", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Performance implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final NotificationUiModel chartAlert;
        private final Set<Button> chartSupportedButtons;
        private final TimeFrame defaultTimeFrame;
        private final DetailedInstrumentEntity detailedInstrumentEntity;
        private final List<HistoryMarketPriceEntity> list;
        private final StockDetailUIModel stockDetailUIModel;
        private final List<TimeFrame> timeFrame;

        public static /* synthetic */ Performance copy$default(Performance performance, List list, StockDetailUIModel stockDetailUIModel, DetailedInstrumentEntity detailedInstrumentEntity, NotificationUiModel notificationUiModel, Set set, List list2, TimeFrame timeFrame, int i, Object obj) {
            if ((i & 1) != 0) {
                list = performance.list;
            }
            if ((i & 2) != 0) {
                stockDetailUIModel = performance.stockDetailUIModel;
            }
            if ((i & 4) != 0) {
                detailedInstrumentEntity = performance.detailedInstrumentEntity;
            }
            if ((i & 8) != 0) {
                notificationUiModel = performance.chartAlert;
            }
            if ((i & 16) != 0) {
                set = performance.chartSupportedButtons;
            }
            if ((i & 32) != 0) {
                list2 = performance.timeFrame;
            }
            if ((i & 64) != 0) {
                timeFrame = performance.defaultTimeFrame;
            }
            List list3 = list2;
            TimeFrame timeFrame2 = timeFrame;
            Set set2 = set;
            DetailedInstrumentEntity detailedInstrumentEntity2 = detailedInstrumentEntity;
            return performance.copy(list, stockDetailUIModel, detailedInstrumentEntity2, notificationUiModel, set2, list3, timeFrame2);
        }

        public final List<HistoryMarketPriceEntity> component1() {
            return this.list;
        }

        /* renamed from: component2, reason: from getter */
        public final StockDetailUIModel getStockDetailUIModel() {
            return this.stockDetailUIModel;
        }

        /* renamed from: component3, reason: from getter */
        public final DetailedInstrumentEntity getDetailedInstrumentEntity() {
            return this.detailedInstrumentEntity;
        }

        /* renamed from: component4, reason: from getter */
        public final NotificationUiModel getChartAlert() {
            return this.chartAlert;
        }

        public final Set<Button> component5() {
            return this.chartSupportedButtons;
        }

        public final List<TimeFrame> component6() {
            return this.timeFrame;
        }

        /* renamed from: component7, reason: from getter */
        public final TimeFrame getDefaultTimeFrame() {
            return this.defaultTimeFrame;
        }

        public final Performance copy(List<HistoryMarketPriceEntity> list, StockDetailUIModel stockDetailUIModel, DetailedInstrumentEntity detailedInstrumentEntity, NotificationUiModel chartAlert, Set<? extends Button> chartSupportedButtons, List<? extends TimeFrame> timeFrame, TimeFrame defaultTimeFrame) {
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            Intrinsics.checkNotNullParameter(chartSupportedButtons, "chartSupportedButtons");
            Intrinsics.checkNotNullParameter(timeFrame, "timeFrame");
            Intrinsics.checkNotNullParameter(defaultTimeFrame, "defaultTimeFrame");
            return new Performance(list, stockDetailUIModel, detailedInstrumentEntity, chartAlert, chartSupportedButtons, timeFrame, defaultTimeFrame);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Performance)) {
                return false;
            }
            Performance performance = (Performance) other;
            return Intrinsics.areEqual(this.list, performance.list) && Intrinsics.areEqual(this.stockDetailUIModel, performance.stockDetailUIModel) && Intrinsics.areEqual(this.detailedInstrumentEntity, performance.detailedInstrumentEntity) && Intrinsics.areEqual(this.chartAlert, performance.chartAlert) && Intrinsics.areEqual(this.chartSupportedButtons, performance.chartSupportedButtons) && Intrinsics.areEqual(this.timeFrame, performance.timeFrame) && Intrinsics.areEqual(this.defaultTimeFrame, performance.defaultTimeFrame);
        }

        public int hashCode() {
            int hashCode = ((this.list.hashCode() * 31) + this.stockDetailUIModel.hashCode()) * 31;
            DetailedInstrumentEntity detailedInstrumentEntity = this.detailedInstrumentEntity;
            int hashCode2 = (hashCode + (detailedInstrumentEntity == null ? 0 : detailedInstrumentEntity.hashCode())) * 31;
            NotificationUiModel notificationUiModel = this.chartAlert;
            return ((((((hashCode2 + (notificationUiModel != null ? notificationUiModel.hashCode() : 0)) * 31) + this.chartSupportedButtons.hashCode()) * 31) + this.timeFrame.hashCode()) * 31) + this.defaultTimeFrame.hashCode();
        }

        public String toString() {
            return "Performance(list=" + this.list + ", stockDetailUIModel=" + this.stockDetailUIModel + ", detailedInstrumentEntity=" + this.detailedInstrumentEntity + ", chartAlert=" + this.chartAlert + ", chartSupportedButtons=" + this.chartSupportedButtons + ", timeFrame=" + this.timeFrame + ", defaultTimeFrame=" + this.defaultTimeFrame + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Performance(List<HistoryMarketPriceEntity> list, StockDetailUIModel stockDetailUIModel, DetailedInstrumentEntity detailedInstrumentEntity, NotificationUiModel notificationUiModel, Set<? extends Button> chartSupportedButtons, List<? extends TimeFrame> timeFrame, TimeFrame defaultTimeFrame) {
            Intrinsics.checkNotNullParameter(list, "list");
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            Intrinsics.checkNotNullParameter(chartSupportedButtons, "chartSupportedButtons");
            Intrinsics.checkNotNullParameter(timeFrame, "timeFrame");
            Intrinsics.checkNotNullParameter(defaultTimeFrame, "defaultTimeFrame");
            this.list = list;
            this.stockDetailUIModel = stockDetailUIModel;
            this.detailedInstrumentEntity = detailedInstrumentEntity;
            this.chartAlert = notificationUiModel;
            this.chartSupportedButtons = chartSupportedButtons;
            this.timeFrame = timeFrame;
            this.defaultTimeFrame = defaultTimeFrame;
        }

        public final List<HistoryMarketPriceEntity> getList() {
            return this.list;
        }

        public final StockDetailUIModel getStockDetailUIModel() {
            return this.stockDetailUIModel;
        }

        public final DetailedInstrumentEntity getDetailedInstrumentEntity() {
            return this.detailedInstrumentEntity;
        }

        public final NotificationUiModel getChartAlert() {
            return this.chartAlert;
        }

        public final Set<Button> getChartSupportedButtons() {
            return this.chartSupportedButtons;
        }

        public final List<TimeFrame> getTimeFrame() {
            return this.timeFrame;
        }

        public final TimeFrame getDefaultTimeFrame() {
            return this.defaultTimeFrame;
        }

        /* compiled from: SectionInstrumentDetail.kt */
        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0007\f\r\u000e\u000f\u0010\u0011\u0012R\u0014\u0010\u0002\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t\u0082\u0001\u0007\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button;", "", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "getEnabled", "()Z", "title", "", "getTitle", "()Ljava/lang/String;", "message", "getMessage", "Sell", "Buy", "AddToRecurringPlan", "SellGS", "CreateXOPortfolio", "ResumeXOApplication", "FillEtnForm", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button$AddToRecurringPlan;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button$Buy;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button$CreateXOPortfolio;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button$FillEtnForm;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button$ResumeXOApplication;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button$Sell;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button$SellGS;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface Button {
            default boolean getEnabled() {
                return true;
            }

            String getMessage();

            String getTitle();

            /* compiled from: SectionInstrumentDetail.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class DefaultImpls {
                @Deprecated
                public static boolean getEnabled(Button button) {
                    return Button.super.getEnabled();
                }
            }

            /* compiled from: SectionInstrumentDetail.kt */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button$Sell;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button;", "title", "", InstrumentTradingActivity.PARAM_PORTFOLIO_PRODUCT_ID, "portfolioId", "portfolioName", "portfolioBasedStock", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;ZLjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getPortfolioProductId", "getPortfolioId", "getPortfolioName", "getPortfolioBasedStock", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getEnabled", "()Z", "getMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class Sell implements Button {
                public static final int $stable = 8;
                private final boolean enabled;
                private final String message;
                private final StockDetailUIModel portfolioBasedStock;
                private final String portfolioId;
                private final String portfolioName;
                private final String portfolioProductId;
                private final String title;

                public static /* synthetic */ Sell copy$default(Sell sell, String str, String str2, String str3, String str4, StockDetailUIModel stockDetailUIModel, boolean z, String str5, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = sell.title;
                    }
                    if ((i & 2) != 0) {
                        str2 = sell.portfolioProductId;
                    }
                    if ((i & 4) != 0) {
                        str3 = sell.portfolioId;
                    }
                    if ((i & 8) != 0) {
                        str4 = sell.portfolioName;
                    }
                    if ((i & 16) != 0) {
                        stockDetailUIModel = sell.portfolioBasedStock;
                    }
                    if ((i & 32) != 0) {
                        z = sell.enabled;
                    }
                    if ((i & 64) != 0) {
                        str5 = sell.message;
                    }
                    boolean z2 = z;
                    String str6 = str5;
                    StockDetailUIModel stockDetailUIModel2 = stockDetailUIModel;
                    String str7 = str3;
                    return sell.copy(str, str2, str7, str4, stockDetailUIModel2, z2, str6);
                }

                /* renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* renamed from: component2, reason: from getter */
                public final String getPortfolioProductId() {
                    return this.portfolioProductId;
                }

                /* renamed from: component3, reason: from getter */
                public final String getPortfolioId() {
                    return this.portfolioId;
                }

                /* renamed from: component4, reason: from getter */
                public final String getPortfolioName() {
                    return this.portfolioName;
                }

                /* renamed from: component5, reason: from getter */
                public final StockDetailUIModel getPortfolioBasedStock() {
                    return this.portfolioBasedStock;
                }

                /* renamed from: component6, reason: from getter */
                public final boolean getEnabled() {
                    return this.enabled;
                }

                /* renamed from: component7, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final Sell copy(String title, String portfolioProductId, String portfolioId, String portfolioName, StockDetailUIModel portfolioBasedStock, boolean enabled, String message) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
                    Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                    Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
                    Intrinsics.checkNotNullParameter(portfolioBasedStock, "portfolioBasedStock");
                    return new Sell(title, portfolioProductId, portfolioId, portfolioName, portfolioBasedStock, enabled, message);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Sell)) {
                        return false;
                    }
                    Sell sell = (Sell) other;
                    return Intrinsics.areEqual(this.title, sell.title) && Intrinsics.areEqual(this.portfolioProductId, sell.portfolioProductId) && Intrinsics.areEqual(this.portfolioId, sell.portfolioId) && Intrinsics.areEqual(this.portfolioName, sell.portfolioName) && Intrinsics.areEqual(this.portfolioBasedStock, sell.portfolioBasedStock) && this.enabled == sell.enabled && Intrinsics.areEqual(this.message, sell.message);
                }

                public int hashCode() {
                    int hashCode = ((((((((((this.title.hashCode() * 31) + this.portfolioProductId.hashCode()) * 31) + this.portfolioId.hashCode()) * 31) + this.portfolioName.hashCode()) * 31) + this.portfolioBasedStock.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31;
                    String str = this.message;
                    return hashCode + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "Sell(title=" + this.title + ", portfolioProductId=" + this.portfolioProductId + ", portfolioId=" + this.portfolioId + ", portfolioName=" + this.portfolioName + ", portfolioBasedStock=" + this.portfolioBasedStock + ", enabled=" + this.enabled + ", message=" + this.message + ")";
                }

                public Sell(String title, String portfolioProductId, String portfolioId, String portfolioName, StockDetailUIModel portfolioBasedStock, boolean z, String str) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
                    Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                    Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
                    Intrinsics.checkNotNullParameter(portfolioBasedStock, "portfolioBasedStock");
                    this.title = title;
                    this.portfolioProductId = portfolioProductId;
                    this.portfolioId = portfolioId;
                    this.portfolioName = portfolioName;
                    this.portfolioBasedStock = portfolioBasedStock;
                    this.enabled = z;
                    this.message = str;
                }

                public /* synthetic */ Sell(String str, String str2, String str3, String str4, StockDetailUIModel stockDetailUIModel, boolean z, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15108getPortfolioAssetsInstrumentChartSellJxLJQgU(), new MfSParam[0]) : str, str2, str3, str4, stockDetailUIModel, z, (i & 64) != 0 ? null : str5);
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public String getTitle() {
                    return this.title;
                }

                public final String getPortfolioProductId() {
                    return this.portfolioProductId;
                }

                public final String getPortfolioId() {
                    return this.portfolioId;
                }

                public final String getPortfolioName() {
                    return this.portfolioName;
                }

                public final StockDetailUIModel getPortfolioBasedStock() {
                    return this.portfolioBasedStock;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public boolean getEnabled() {
                    return this.enabled;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public String getMessage() {
                    return this.message;
                }
            }

            /* compiled from: SectionInstrumentDetail.kt */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J[\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0016\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006)"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button$Buy;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button;", "title", "", InstrumentTradingActivity.PARAM_PORTFOLIO_PRODUCT_ID, "portfolioId", "portfolioName", "recurringPlanAvailable", "", "portfolioBasedStock", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/moneyfarm/sections/instrument/model/StockDetailUIModel;ZLjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getPortfolioProductId", "getPortfolioId", "getPortfolioName", "getRecurringPlanAvailable", "()Z", "getPortfolioBasedStock", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getEnabled", "getMessage", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class Buy implements Button {
                public static final int $stable = 8;
                private final boolean enabled;
                private final String message;
                private final StockDetailUIModel portfolioBasedStock;
                private final String portfolioId;
                private final String portfolioName;
                private final String portfolioProductId;
                private final boolean recurringPlanAvailable;
                private final String title;

                public static /* synthetic */ Buy copy$default(Buy buy, String str, String str2, String str3, String str4, boolean z, StockDetailUIModel stockDetailUIModel, boolean z2, String str5, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = buy.title;
                    }
                    if ((i & 2) != 0) {
                        str2 = buy.portfolioProductId;
                    }
                    if ((i & 4) != 0) {
                        str3 = buy.portfolioId;
                    }
                    if ((i & 8) != 0) {
                        str4 = buy.portfolioName;
                    }
                    if ((i & 16) != 0) {
                        z = buy.recurringPlanAvailable;
                    }
                    if ((i & 32) != 0) {
                        stockDetailUIModel = buy.portfolioBasedStock;
                    }
                    if ((i & 64) != 0) {
                        z2 = buy.enabled;
                    }
                    if ((i & 128) != 0) {
                        str5 = buy.message;
                    }
                    boolean z3 = z2;
                    String str6 = str5;
                    boolean z4 = z;
                    StockDetailUIModel stockDetailUIModel2 = stockDetailUIModel;
                    return buy.copy(str, str2, str3, str4, z4, stockDetailUIModel2, z3, str6);
                }

                /* renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* renamed from: component2, reason: from getter */
                public final String getPortfolioProductId() {
                    return this.portfolioProductId;
                }

                /* renamed from: component3, reason: from getter */
                public final String getPortfolioId() {
                    return this.portfolioId;
                }

                /* renamed from: component4, reason: from getter */
                public final String getPortfolioName() {
                    return this.portfolioName;
                }

                /* renamed from: component5, reason: from getter */
                public final boolean getRecurringPlanAvailable() {
                    return this.recurringPlanAvailable;
                }

                /* renamed from: component6, reason: from getter */
                public final StockDetailUIModel getPortfolioBasedStock() {
                    return this.portfolioBasedStock;
                }

                /* renamed from: component7, reason: from getter */
                public final boolean getEnabled() {
                    return this.enabled;
                }

                /* renamed from: component8, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final Buy copy(String title, String portfolioProductId, String portfolioId, String portfolioName, boolean recurringPlanAvailable, StockDetailUIModel portfolioBasedStock, boolean enabled, String message) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
                    Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                    Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
                    Intrinsics.checkNotNullParameter(portfolioBasedStock, "portfolioBasedStock");
                    return new Buy(title, portfolioProductId, portfolioId, portfolioName, recurringPlanAvailable, portfolioBasedStock, enabled, message);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Buy)) {
                        return false;
                    }
                    Buy buy = (Buy) other;
                    return Intrinsics.areEqual(this.title, buy.title) && Intrinsics.areEqual(this.portfolioProductId, buy.portfolioProductId) && Intrinsics.areEqual(this.portfolioId, buy.portfolioId) && Intrinsics.areEqual(this.portfolioName, buy.portfolioName) && this.recurringPlanAvailable == buy.recurringPlanAvailable && Intrinsics.areEqual(this.portfolioBasedStock, buy.portfolioBasedStock) && this.enabled == buy.enabled && Intrinsics.areEqual(this.message, buy.message);
                }

                public int hashCode() {
                    int hashCode = ((((((((((((this.title.hashCode() * 31) + this.portfolioProductId.hashCode()) * 31) + this.portfolioId.hashCode()) * 31) + this.portfolioName.hashCode()) * 31) + Boolean.hashCode(this.recurringPlanAvailable)) * 31) + this.portfolioBasedStock.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31;
                    String str = this.message;
                    return hashCode + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "Buy(title=" + this.title + ", portfolioProductId=" + this.portfolioProductId + ", portfolioId=" + this.portfolioId + ", portfolioName=" + this.portfolioName + ", recurringPlanAvailable=" + this.recurringPlanAvailable + ", portfolioBasedStock=" + this.portfolioBasedStock + ", enabled=" + this.enabled + ", message=" + this.message + ")";
                }

                public Buy(String title, String portfolioProductId, String portfolioId, String portfolioName, boolean z, StockDetailUIModel portfolioBasedStock, boolean z2, String str) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
                    Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                    Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
                    Intrinsics.checkNotNullParameter(portfolioBasedStock, "portfolioBasedStock");
                    this.title = title;
                    this.portfolioProductId = portfolioProductId;
                    this.portfolioId = portfolioId;
                    this.portfolioName = portfolioName;
                    this.recurringPlanAvailable = z;
                    this.portfolioBasedStock = portfolioBasedStock;
                    this.enabled = z2;
                    this.message = str;
                }

                public /* synthetic */ Buy(String str, String str2, String str3, String str4, boolean z, StockDetailUIModel stockDetailUIModel, boolean z2, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, str2, str3, str4, z, stockDetailUIModel, z2, (i & 128) != 0 ? null : str5);
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public String getTitle() {
                    return this.title;
                }

                public final String getPortfolioProductId() {
                    return this.portfolioProductId;
                }

                public final String getPortfolioId() {
                    return this.portfolioId;
                }

                public final String getPortfolioName() {
                    return this.portfolioName;
                }

                public final boolean getRecurringPlanAvailable() {
                    return this.recurringPlanAvailable;
                }

                public final StockDetailUIModel getPortfolioBasedStock() {
                    return this.portfolioBasedStock;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public boolean getEnabled() {
                    return this.enabled;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public String getMessage() {
                    return this.message;
                }
            }

            /* compiled from: SectionInstrumentDetail.kt */
            @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button$AddToRecurringPlan;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button;", "title", "", InstrumentTradingActivity.PARAM_PORTFOLIO_PRODUCT_ID, "portfolioId", "portfolioName", "portfolioBasedStock", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "message", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Ljava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getPortfolioProductId", "getPortfolioId", "getPortfolioName", "getPortfolioBasedStock", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getMessage", "getEnabled", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class AddToRecurringPlan implements Button {
                public static final int $stable = 8;
                private final boolean enabled;
                private final String message;
                private final StockDetailUIModel portfolioBasedStock;
                private final String portfolioId;
                private final String portfolioName;
                private final String portfolioProductId;
                private final String title;

                public static /* synthetic */ AddToRecurringPlan copy$default(AddToRecurringPlan addToRecurringPlan, String str, String str2, String str3, String str4, StockDetailUIModel stockDetailUIModel, String str5, boolean z, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = addToRecurringPlan.title;
                    }
                    if ((i & 2) != 0) {
                        str2 = addToRecurringPlan.portfolioProductId;
                    }
                    if ((i & 4) != 0) {
                        str3 = addToRecurringPlan.portfolioId;
                    }
                    if ((i & 8) != 0) {
                        str4 = addToRecurringPlan.portfolioName;
                    }
                    if ((i & 16) != 0) {
                        stockDetailUIModel = addToRecurringPlan.portfolioBasedStock;
                    }
                    if ((i & 32) != 0) {
                        str5 = addToRecurringPlan.message;
                    }
                    if ((i & 64) != 0) {
                        z = addToRecurringPlan.enabled;
                    }
                    String str6 = str5;
                    boolean z2 = z;
                    StockDetailUIModel stockDetailUIModel2 = stockDetailUIModel;
                    String str7 = str3;
                    return addToRecurringPlan.copy(str, str2, str7, str4, stockDetailUIModel2, str6, z2);
                }

                /* renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* renamed from: component2, reason: from getter */
                public final String getPortfolioProductId() {
                    return this.portfolioProductId;
                }

                /* renamed from: component3, reason: from getter */
                public final String getPortfolioId() {
                    return this.portfolioId;
                }

                /* renamed from: component4, reason: from getter */
                public final String getPortfolioName() {
                    return this.portfolioName;
                }

                /* renamed from: component5, reason: from getter */
                public final StockDetailUIModel getPortfolioBasedStock() {
                    return this.portfolioBasedStock;
                }

                /* renamed from: component6, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                /* renamed from: component7, reason: from getter */
                public final boolean getEnabled() {
                    return this.enabled;
                }

                public final AddToRecurringPlan copy(String title, String portfolioProductId, String portfolioId, String portfolioName, StockDetailUIModel portfolioBasedStock, String message, boolean enabled) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
                    Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                    Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
                    Intrinsics.checkNotNullParameter(portfolioBasedStock, "portfolioBasedStock");
                    return new AddToRecurringPlan(title, portfolioProductId, portfolioId, portfolioName, portfolioBasedStock, message, enabled);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof AddToRecurringPlan)) {
                        return false;
                    }
                    AddToRecurringPlan addToRecurringPlan = (AddToRecurringPlan) other;
                    return Intrinsics.areEqual(this.title, addToRecurringPlan.title) && Intrinsics.areEqual(this.portfolioProductId, addToRecurringPlan.portfolioProductId) && Intrinsics.areEqual(this.portfolioId, addToRecurringPlan.portfolioId) && Intrinsics.areEqual(this.portfolioName, addToRecurringPlan.portfolioName) && Intrinsics.areEqual(this.portfolioBasedStock, addToRecurringPlan.portfolioBasedStock) && Intrinsics.areEqual(this.message, addToRecurringPlan.message) && this.enabled == addToRecurringPlan.enabled;
                }

                public int hashCode() {
                    int hashCode = ((((((((this.title.hashCode() * 31) + this.portfolioProductId.hashCode()) * 31) + this.portfolioId.hashCode()) * 31) + this.portfolioName.hashCode()) * 31) + this.portfolioBasedStock.hashCode()) * 31;
                    String str = this.message;
                    return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.enabled);
                }

                public String toString() {
                    return "AddToRecurringPlan(title=" + this.title + ", portfolioProductId=" + this.portfolioProductId + ", portfolioId=" + this.portfolioId + ", portfolioName=" + this.portfolioName + ", portfolioBasedStock=" + this.portfolioBasedStock + ", message=" + this.message + ", enabled=" + this.enabled + ")";
                }

                public AddToRecurringPlan(String title, String portfolioProductId, String portfolioId, String portfolioName, StockDetailUIModel portfolioBasedStock, String str, boolean z) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
                    Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                    Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
                    Intrinsics.checkNotNullParameter(portfolioBasedStock, "portfolioBasedStock");
                    this.title = title;
                    this.portfolioProductId = portfolioProductId;
                    this.portfolioId = portfolioId;
                    this.portfolioName = portfolioName;
                    this.portfolioBasedStock = portfolioBasedStock;
                    this.message = str;
                    this.enabled = z;
                }

                public /* synthetic */ AddToRecurringPlan(String str, String str2, String str3, String str4, StockDetailUIModel stockDetailUIModel, String str5, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15093getPortfolioAssetsInstrumentChartFromRecurringJxLJQgU(), new MfSParam[0]) : str, str2, str3, str4, stockDetailUIModel, (i & 32) != 0 ? null : str5, z);
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public String getTitle() {
                    return this.title;
                }

                public final String getPortfolioProductId() {
                    return this.portfolioProductId;
                }

                public final String getPortfolioId() {
                    return this.portfolioId;
                }

                public final String getPortfolioName() {
                    return this.portfolioName;
                }

                public final StockDetailUIModel getPortfolioBasedStock() {
                    return this.portfolioBasedStock;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public String getMessage() {
                    return this.message;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public boolean getEnabled() {
                    return this.enabled;
                }
            }

            /* compiled from: SectionInstrumentDetail.kt */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button$SellGS;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button;", "title", "", "portfolioId", "instrumentDetail", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getPortfolioId", "getInstrumentDetail", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "getMessage", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class SellGS implements Button {
                public static final int $stable = 8;
                private final DetailedInstrumentEntity instrumentDetail;
                private final String message;
                private final String portfolioId;
                private final String title;

                public static /* synthetic */ SellGS copy$default(SellGS sellGS, String str, String str2, DetailedInstrumentEntity detailedInstrumentEntity, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = sellGS.title;
                    }
                    if ((i & 2) != 0) {
                        str2 = sellGS.portfolioId;
                    }
                    if ((i & 4) != 0) {
                        detailedInstrumentEntity = sellGS.instrumentDetail;
                    }
                    if ((i & 8) != 0) {
                        str3 = sellGS.message;
                    }
                    return sellGS.copy(str, str2, detailedInstrumentEntity, str3);
                }

                /* renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* renamed from: component2, reason: from getter */
                public final String getPortfolioId() {
                    return this.portfolioId;
                }

                /* renamed from: component3, reason: from getter */
                public final DetailedInstrumentEntity getInstrumentDetail() {
                    return this.instrumentDetail;
                }

                /* renamed from: component4, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final SellGS copy(String title, String portfolioId, DetailedInstrumentEntity instrumentDetail, String message) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                    Intrinsics.checkNotNullParameter(instrumentDetail, "instrumentDetail");
                    return new SellGS(title, portfolioId, instrumentDetail, message);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof SellGS)) {
                        return false;
                    }
                    SellGS sellGS = (SellGS) other;
                    return Intrinsics.areEqual(this.title, sellGS.title) && Intrinsics.areEqual(this.portfolioId, sellGS.portfolioId) && Intrinsics.areEqual(this.instrumentDetail, sellGS.instrumentDetail) && Intrinsics.areEqual(this.message, sellGS.message);
                }

                public int hashCode() {
                    int hashCode = ((((this.title.hashCode() * 31) + this.portfolioId.hashCode()) * 31) + this.instrumentDetail.hashCode()) * 31;
                    String str = this.message;
                    return hashCode + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "SellGS(title=" + this.title + ", portfolioId=" + this.portfolioId + ", instrumentDetail=" + this.instrumentDetail + ", message=" + this.message + ")";
                }

                public SellGS(String title, String portfolioId, DetailedInstrumentEntity instrumentDetail, String str) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                    Intrinsics.checkNotNullParameter(instrumentDetail, "instrumentDetail");
                    this.title = title;
                    this.portfolioId = portfolioId;
                    this.instrumentDetail = instrumentDetail;
                    this.message = str;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public boolean getEnabled() {
                    return super.getEnabled();
                }

                public /* synthetic */ SellGS(String str, String str2, DetailedInstrumentEntity detailedInstrumentEntity, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this((i & 1) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15108getPortfolioAssetsInstrumentChartSellJxLJQgU(), new MfSParam[0]) : str, str2, detailedInstrumentEntity, (i & 8) != 0 ? null : str3);
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public String getTitle() {
                    return this.title;
                }

                public final String getPortfolioId() {
                    return this.portfolioId;
                }

                public final DetailedInstrumentEntity getInstrumentDetail() {
                    return this.instrumentDetail;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public String getMessage() {
                    return this.message;
                }
            }

            /* compiled from: SectionInstrumentDetail.kt */
            @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0011R\u0016\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button$CreateXOPortfolio;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button;", "title", "", "product", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "instrumentId", "isRecurring", "", "message", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/XOProductEntity;Ljava/lang/String;ZLjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getProduct", "()Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "getInstrumentId", "()Z", "getMessage", "component1", "component2", "component3", "component4", "component5", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class CreateXOPortfolio implements Button {
                public static final int $stable = 0;
                private final String instrumentId;
                private final boolean isRecurring;
                private final String message;
                private final XOProductEntity product;
                private final String title;

                public static /* synthetic */ CreateXOPortfolio copy$default(CreateXOPortfolio createXOPortfolio, String str, XOProductEntity xOProductEntity, String str2, boolean z, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = createXOPortfolio.title;
                    }
                    if ((i & 2) != 0) {
                        xOProductEntity = createXOPortfolio.product;
                    }
                    if ((i & 4) != 0) {
                        str2 = createXOPortfolio.instrumentId;
                    }
                    if ((i & 8) != 0) {
                        z = createXOPortfolio.isRecurring;
                    }
                    if ((i & 16) != 0) {
                        str3 = createXOPortfolio.message;
                    }
                    String str4 = str3;
                    String str5 = str2;
                    return createXOPortfolio.copy(str, xOProductEntity, str5, z, str4);
                }

                /* renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* renamed from: component2, reason: from getter */
                public final XOProductEntity getProduct() {
                    return this.product;
                }

                /* renamed from: component3, reason: from getter */
                public final String getInstrumentId() {
                    return this.instrumentId;
                }

                /* renamed from: component4, reason: from getter */
                public final boolean getIsRecurring() {
                    return this.isRecurring;
                }

                /* renamed from: component5, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final CreateXOPortfolio copy(String title, XOProductEntity product, String instrumentId, boolean isRecurring, String message) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(product, "product");
                    Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
                    return new CreateXOPortfolio(title, product, instrumentId, isRecurring, message);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof CreateXOPortfolio)) {
                        return false;
                    }
                    CreateXOPortfolio createXOPortfolio = (CreateXOPortfolio) other;
                    return Intrinsics.areEqual(this.title, createXOPortfolio.title) && this.product == createXOPortfolio.product && Intrinsics.areEqual(this.instrumentId, createXOPortfolio.instrumentId) && this.isRecurring == createXOPortfolio.isRecurring && Intrinsics.areEqual(this.message, createXOPortfolio.message);
                }

                public int hashCode() {
                    int hashCode = ((((((this.title.hashCode() * 31) + this.product.hashCode()) * 31) + this.instrumentId.hashCode()) * 31) + Boolean.hashCode(this.isRecurring)) * 31;
                    String str = this.message;
                    return hashCode + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "CreateXOPortfolio(title=" + this.title + ", product=" + this.product + ", instrumentId=" + this.instrumentId + ", isRecurring=" + this.isRecurring + ", message=" + this.message + ")";
                }

                public CreateXOPortfolio(String title, XOProductEntity product, String instrumentId, boolean z, String str) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(product, "product");
                    Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
                    this.title = title;
                    this.product = product;
                    this.instrumentId = instrumentId;
                    this.isRecurring = z;
                    this.message = str;
                }

                public /* synthetic */ CreateXOPortfolio(String str, XOProductEntity xOProductEntity, String str2, boolean z, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, xOProductEntity, str2, z, (i & 16) != 0 ? null : str3);
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public boolean getEnabled() {
                    return super.getEnabled();
                }

                public final String getInstrumentId() {
                    return this.instrumentId;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public String getMessage() {
                    return this.message;
                }

                public final XOProductEntity getProduct() {
                    return this.product;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public String getTitle() {
                    return this.title;
                }

                public final boolean isRecurring() {
                    return this.isRecurring;
                }
            }

            /* compiled from: SectionInstrumentDetail.kt */
            @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button$ResumeXOApplication;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button;", "title", "", "product", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "applicationId", "message", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/XOProductEntity;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getProduct", "()Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "getApplicationId", "getMessage", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class ResumeXOApplication implements Button {
                public static final int $stable = 0;
                private final String applicationId;
                private final String message;
                private final XOProductEntity product;
                private final String title;

                public static /* synthetic */ ResumeXOApplication copy$default(ResumeXOApplication resumeXOApplication, String str, XOProductEntity xOProductEntity, String str2, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = resumeXOApplication.title;
                    }
                    if ((i & 2) != 0) {
                        xOProductEntity = resumeXOApplication.product;
                    }
                    if ((i & 4) != 0) {
                        str2 = resumeXOApplication.applicationId;
                    }
                    if ((i & 8) != 0) {
                        str3 = resumeXOApplication.message;
                    }
                    return resumeXOApplication.copy(str, xOProductEntity, str2, str3);
                }

                /* renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* renamed from: component2, reason: from getter */
                public final XOProductEntity getProduct() {
                    return this.product;
                }

                /* renamed from: component3, reason: from getter */
                public final String getApplicationId() {
                    return this.applicationId;
                }

                /* renamed from: component4, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final ResumeXOApplication copy(String title, XOProductEntity product, String applicationId, String message) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(product, "product");
                    Intrinsics.checkNotNullParameter(applicationId, "applicationId");
                    return new ResumeXOApplication(title, product, applicationId, message);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ResumeXOApplication)) {
                        return false;
                    }
                    ResumeXOApplication resumeXOApplication = (ResumeXOApplication) other;
                    return Intrinsics.areEqual(this.title, resumeXOApplication.title) && this.product == resumeXOApplication.product && Intrinsics.areEqual(this.applicationId, resumeXOApplication.applicationId) && Intrinsics.areEqual(this.message, resumeXOApplication.message);
                }

                public int hashCode() {
                    int hashCode = ((((this.title.hashCode() * 31) + this.product.hashCode()) * 31) + this.applicationId.hashCode()) * 31;
                    String str = this.message;
                    return hashCode + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "ResumeXOApplication(title=" + this.title + ", product=" + this.product + ", applicationId=" + this.applicationId + ", message=" + this.message + ")";
                }

                public ResumeXOApplication(String title, XOProductEntity product, String applicationId, String str) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    Intrinsics.checkNotNullParameter(product, "product");
                    Intrinsics.checkNotNullParameter(applicationId, "applicationId");
                    this.title = title;
                    this.product = product;
                    this.applicationId = applicationId;
                    this.message = str;
                }

                public /* synthetic */ ResumeXOApplication(String str, XOProductEntity xOProductEntity, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
                    this(str, xOProductEntity, str2, (i & 8) != 0 ? null : str3);
                }

                public final String getApplicationId() {
                    return this.applicationId;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public boolean getEnabled() {
                    return super.getEnabled();
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public String getMessage() {
                    return this.message;
                }

                public final XOProductEntity getProduct() {
                    return this.product;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public String getTitle() {
                    return this.title;
                }
            }

            /* compiled from: SectionInstrumentDetail.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button$FillEtnForm;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button;", "title", "", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "message", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getEnabled", "()Z", "getMessage", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class FillEtnForm implements Button {
                public static final int $stable = 0;
                private final boolean enabled;
                private final String message;
                private final String title;

                public static /* synthetic */ FillEtnForm copy$default(FillEtnForm fillEtnForm, String str, boolean z, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = fillEtnForm.title;
                    }
                    if ((i & 2) != 0) {
                        z = fillEtnForm.enabled;
                    }
                    if ((i & 4) != 0) {
                        str2 = fillEtnForm.message;
                    }
                    return fillEtnForm.copy(str, z, str2);
                }

                /* renamed from: component1, reason: from getter */
                public final String getTitle() {
                    return this.title;
                }

                /* renamed from: component2, reason: from getter */
                public final boolean getEnabled() {
                    return this.enabled;
                }

                /* renamed from: component3, reason: from getter */
                public final String getMessage() {
                    return this.message;
                }

                public final FillEtnForm copy(String title, boolean enabled, String message) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    return new FillEtnForm(title, enabled, message);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof FillEtnForm)) {
                        return false;
                    }
                    FillEtnForm fillEtnForm = (FillEtnForm) other;
                    return Intrinsics.areEqual(this.title, fillEtnForm.title) && this.enabled == fillEtnForm.enabled && Intrinsics.areEqual(this.message, fillEtnForm.message);
                }

                public int hashCode() {
                    int hashCode = ((this.title.hashCode() * 31) + Boolean.hashCode(this.enabled)) * 31;
                    String str = this.message;
                    return hashCode + (str == null ? 0 : str.hashCode());
                }

                public String toString() {
                    return "FillEtnForm(title=" + this.title + ", enabled=" + this.enabled + ", message=" + this.message + ")";
                }

                public FillEtnForm(String title, boolean z, String str) {
                    Intrinsics.checkNotNullParameter(title, "title");
                    this.title = title;
                    this.enabled = z;
                    this.message = str;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public boolean getEnabled() {
                    return this.enabled;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public String getMessage() {
                    return this.message;
                }

                @Override // com.moneyfarm.sections.instrument.SectionInstrumentDetail.Performance.Button
                public String getTitle() {
                    return this.title;
                }
            }
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$ButtonsSection;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "buttons", "", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Performance$Button;", "infoMessage", "", "<init>", "(Ljava/util/Set;Ljava/lang/String;)V", "getButtons", "()Ljava/util/Set;", "getInfoMessage", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class ButtonsSection implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final Set<Performance.Button> buttons;
        private final String infoMessage;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ButtonsSection copy$default(ButtonsSection buttonsSection, Set set, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                set = buttonsSection.buttons;
            }
            if ((i & 2) != 0) {
                str = buttonsSection.infoMessage;
            }
            return buttonsSection.copy(set, str);
        }

        public final Set<Performance.Button> component1() {
            return this.buttons;
        }

        /* renamed from: component2, reason: from getter */
        public final String getInfoMessage() {
            return this.infoMessage;
        }

        public final ButtonsSection copy(Set<? extends Performance.Button> buttons, String infoMessage) {
            Intrinsics.checkNotNullParameter(buttons, "buttons");
            return new ButtonsSection(buttons, infoMessage);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ButtonsSection)) {
                return false;
            }
            ButtonsSection buttonsSection = (ButtonsSection) other;
            return Intrinsics.areEqual(this.buttons, buttonsSection.buttons) && Intrinsics.areEqual(this.infoMessage, buttonsSection.infoMessage);
        }

        public int hashCode() {
            int hashCode = this.buttons.hashCode() * 31;
            String str = this.infoMessage;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "ButtonsSection(buttons=" + this.buttons + ", infoMessage=" + this.infoMessage + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ButtonsSection(Set<? extends Performance.Button> buttons, String str) {
            Intrinsics.checkNotNullParameter(buttons, "buttons");
            this.buttons = buttons;
            this.infoMessage = str;
        }

        public /* synthetic */ ButtonsSection(Set set, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(set, (i & 2) != 0 ? null : str);
        }

        public final Set<Performance.Button> getButtons() {
            return this.buttons;
        }

        public final String getInfoMessage() {
            return this.infoMessage;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b0\tHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010$J\t\u00103\u001a\u00020\u0011HÆ\u0003J\t\u00104\u001a\u00020\u0011HÆ\u0003J\t\u00105\u001a\u00020\u0011HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u0090\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u00108J\u0013\u00109\u001a\u00020\u00112\b\u0010:\u001a\u0004\u0018\u00010;HÖ\u0003J\t\u0010<\u001a\u00020=HÖ\u0001J\t\u0010>\u001a\u00020\u000bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\u0013\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006?"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$PerformanceChart;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "timeFrameSelected", "Lcom/moneyfarm/ui/models/TimeFrame;", "previousPrice", "Ljava/math/BigDecimal;", "historyUiModel", "Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel;", "timeFrameOptions", "", "legendPoints", "", "marketPrice", "Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "limitChartPrice", "", "marketIsOpen", "", "infoIconIsVisible", "animateLine", "onPerformanceLinearChartListener", "Lcom/moneyfarm/ui/common/PerformanceLinearChartView$OnPerformanceLinearChartListener;", "<init>", "(Lcom/moneyfarm/ui/models/TimeFrame;Ljava/math/BigDecimal;Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;Ljava/lang/Float;ZZZLcom/moneyfarm/ui/common/PerformanceLinearChartView$OnPerformanceLinearChartListener;)V", "getTimeFrameSelected", "()Lcom/moneyfarm/ui/models/TimeFrame;", "getPreviousPrice", "()Ljava/math/BigDecimal;", "getHistoryUiModel", "()Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel;", "getTimeFrameOptions", "()Ljava/util/List;", "getLegendPoints", "getMarketPrice", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "getLimitChartPrice", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getMarketIsOpen", "()Z", "getInfoIconIsVisible", "getAnimateLine", "getOnPerformanceLinearChartListener", "()Lcom/moneyfarm/ui/common/PerformanceLinearChartView$OnPerformanceLinearChartListener;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Lcom/moneyfarm/ui/models/TimeFrame;Ljava/math/BigDecimal;Lcom/moneyfarm/sections/instrument/model/HistoriesUIModel;Ljava/util/List;Ljava/util/List;Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;Ljava/lang/Float;ZZZLcom/moneyfarm/ui/common/PerformanceLinearChartView$OnPerformanceLinearChartListener;)Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$PerformanceChart;", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PerformanceChart implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final boolean animateLine;
        private final HistoriesUIModel historyUiModel;
        private final boolean infoIconIsVisible;
        private final List<String> legendPoints;
        private final Float limitChartPrice;
        private final boolean marketIsOpen;
        private final HistoryMarketPriceEntity marketPrice;
        private final PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener;
        private final BigDecimal previousPrice;
        private final List<TimeFrame> timeFrameOptions;
        private final TimeFrame timeFrameSelected;

        public static /* synthetic */ PerformanceChart copy$default(PerformanceChart performanceChart, TimeFrame timeFrame, BigDecimal bigDecimal, HistoriesUIModel historiesUIModel, List list, List list2, HistoryMarketPriceEntity historyMarketPriceEntity, Float f, boolean z, boolean z2, boolean z3, PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener, int i, Object obj) {
            if ((i & 1) != 0) {
                timeFrame = performanceChart.timeFrameSelected;
            }
            if ((i & 2) != 0) {
                bigDecimal = performanceChart.previousPrice;
            }
            if ((i & 4) != 0) {
                historiesUIModel = performanceChart.historyUiModel;
            }
            if ((i & 8) != 0) {
                list = performanceChart.timeFrameOptions;
            }
            if ((i & 16) != 0) {
                list2 = performanceChart.legendPoints;
            }
            if ((i & 32) != 0) {
                historyMarketPriceEntity = performanceChart.marketPrice;
            }
            if ((i & 64) != 0) {
                f = performanceChart.limitChartPrice;
            }
            if ((i & 128) != 0) {
                z = performanceChart.marketIsOpen;
            }
            if ((i & 256) != 0) {
                z2 = performanceChart.infoIconIsVisible;
            }
            if ((i & 512) != 0) {
                z3 = performanceChart.animateLine;
            }
            if ((i & 1024) != 0) {
                onPerformanceLinearChartListener = performanceChart.onPerformanceLinearChartListener;
            }
            boolean z4 = z3;
            PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener2 = onPerformanceLinearChartListener;
            boolean z5 = z;
            boolean z6 = z2;
            HistoryMarketPriceEntity historyMarketPriceEntity2 = historyMarketPriceEntity;
            Float f2 = f;
            List list3 = list2;
            HistoriesUIModel historiesUIModel2 = historiesUIModel;
            return performanceChart.copy(timeFrame, bigDecimal, historiesUIModel2, list, list3, historyMarketPriceEntity2, f2, z5, z6, z4, onPerformanceLinearChartListener2);
        }

        /* renamed from: component1, reason: from getter */
        public final TimeFrame getTimeFrameSelected() {
            return this.timeFrameSelected;
        }

        /* renamed from: component10, reason: from getter */
        public final boolean getAnimateLine() {
            return this.animateLine;
        }

        /* renamed from: component11, reason: from getter */
        public final PerformanceLinearChartView.OnPerformanceLinearChartListener getOnPerformanceLinearChartListener() {
            return this.onPerformanceLinearChartListener;
        }

        /* renamed from: component2, reason: from getter */
        public final BigDecimal getPreviousPrice() {
            return this.previousPrice;
        }

        /* renamed from: component3, reason: from getter */
        public final HistoriesUIModel getHistoryUiModel() {
            return this.historyUiModel;
        }

        public final List<TimeFrame> component4() {
            return this.timeFrameOptions;
        }

        public final List<String> component5() {
            return this.legendPoints;
        }

        /* renamed from: component6, reason: from getter */
        public final HistoryMarketPriceEntity getMarketPrice() {
            return this.marketPrice;
        }

        /* renamed from: component7, reason: from getter */
        public final Float getLimitChartPrice() {
            return this.limitChartPrice;
        }

        /* renamed from: component8, reason: from getter */
        public final boolean getMarketIsOpen() {
            return this.marketIsOpen;
        }

        /* renamed from: component9, reason: from getter */
        public final boolean getInfoIconIsVisible() {
            return this.infoIconIsVisible;
        }

        public final PerformanceChart copy(TimeFrame timeFrameSelected, BigDecimal previousPrice, HistoriesUIModel historyUiModel, List<? extends TimeFrame> timeFrameOptions, List<String> legendPoints, HistoryMarketPriceEntity marketPrice, Float limitChartPrice, boolean marketIsOpen, boolean infoIconIsVisible, boolean animateLine, PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener) {
            Intrinsics.checkNotNullParameter(timeFrameSelected, "timeFrameSelected");
            Intrinsics.checkNotNullParameter(historyUiModel, "historyUiModel");
            Intrinsics.checkNotNullParameter(timeFrameOptions, "timeFrameOptions");
            Intrinsics.checkNotNullParameter(legendPoints, "legendPoints");
            return new PerformanceChart(timeFrameSelected, previousPrice, historyUiModel, timeFrameOptions, legendPoints, marketPrice, limitChartPrice, marketIsOpen, infoIconIsVisible, animateLine, onPerformanceLinearChartListener);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PerformanceChart)) {
                return false;
            }
            PerformanceChart performanceChart = (PerformanceChart) other;
            return Intrinsics.areEqual(this.timeFrameSelected, performanceChart.timeFrameSelected) && Intrinsics.areEqual(this.previousPrice, performanceChart.previousPrice) && Intrinsics.areEqual(this.historyUiModel, performanceChart.historyUiModel) && Intrinsics.areEqual(this.timeFrameOptions, performanceChart.timeFrameOptions) && Intrinsics.areEqual(this.legendPoints, performanceChart.legendPoints) && Intrinsics.areEqual(this.marketPrice, performanceChart.marketPrice) && Intrinsics.areEqual((Object) this.limitChartPrice, (Object) performanceChart.limitChartPrice) && this.marketIsOpen == performanceChart.marketIsOpen && this.infoIconIsVisible == performanceChart.infoIconIsVisible && this.animateLine == performanceChart.animateLine && Intrinsics.areEqual(this.onPerformanceLinearChartListener, performanceChart.onPerformanceLinearChartListener);
        }

        public int hashCode() {
            int hashCode = this.timeFrameSelected.hashCode() * 31;
            BigDecimal bigDecimal = this.previousPrice;
            int hashCode2 = (((((((hashCode + (bigDecimal == null ? 0 : bigDecimal.hashCode())) * 31) + this.historyUiModel.hashCode()) * 31) + this.timeFrameOptions.hashCode()) * 31) + this.legendPoints.hashCode()) * 31;
            HistoryMarketPriceEntity historyMarketPriceEntity = this.marketPrice;
            int hashCode3 = (hashCode2 + (historyMarketPriceEntity == null ? 0 : historyMarketPriceEntity.hashCode())) * 31;
            Float f = this.limitChartPrice;
            int hashCode4 = (((((((hashCode3 + (f == null ? 0 : f.hashCode())) * 31) + Boolean.hashCode(this.marketIsOpen)) * 31) + Boolean.hashCode(this.infoIconIsVisible)) * 31) + Boolean.hashCode(this.animateLine)) * 31;
            PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener = this.onPerformanceLinearChartListener;
            return hashCode4 + (onPerformanceLinearChartListener != null ? onPerformanceLinearChartListener.hashCode() : 0);
        }

        public String toString() {
            return "PerformanceChart(timeFrameSelected=" + this.timeFrameSelected + ", previousPrice=" + this.previousPrice + ", historyUiModel=" + this.historyUiModel + ", timeFrameOptions=" + this.timeFrameOptions + ", legendPoints=" + this.legendPoints + ", marketPrice=" + this.marketPrice + ", limitChartPrice=" + this.limitChartPrice + ", marketIsOpen=" + this.marketIsOpen + ", infoIconIsVisible=" + this.infoIconIsVisible + ", animateLine=" + this.animateLine + ", onPerformanceLinearChartListener=" + this.onPerformanceLinearChartListener + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public PerformanceChart(TimeFrame timeFrameSelected, BigDecimal bigDecimal, HistoriesUIModel historyUiModel, List<? extends TimeFrame> timeFrameOptions, List<String> legendPoints, HistoryMarketPriceEntity historyMarketPriceEntity, Float f, boolean z, boolean z2, boolean z3, PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener) {
            Intrinsics.checkNotNullParameter(timeFrameSelected, "timeFrameSelected");
            Intrinsics.checkNotNullParameter(historyUiModel, "historyUiModel");
            Intrinsics.checkNotNullParameter(timeFrameOptions, "timeFrameOptions");
            Intrinsics.checkNotNullParameter(legendPoints, "legendPoints");
            this.timeFrameSelected = timeFrameSelected;
            this.previousPrice = bigDecimal;
            this.historyUiModel = historyUiModel;
            this.timeFrameOptions = timeFrameOptions;
            this.legendPoints = legendPoints;
            this.marketPrice = historyMarketPriceEntity;
            this.limitChartPrice = f;
            this.marketIsOpen = z;
            this.infoIconIsVisible = z2;
            this.animateLine = z3;
            this.onPerformanceLinearChartListener = onPerformanceLinearChartListener;
        }

        public /* synthetic */ PerformanceChart(TimeFrame timeFrame, BigDecimal bigDecimal, HistoriesUIModel historiesUIModel, List list, List list2, HistoryMarketPriceEntity historyMarketPriceEntity, Float f, boolean z, boolean z2, boolean z3, PerformanceLinearChartView.OnPerformanceLinearChartListener onPerformanceLinearChartListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(timeFrame, bigDecimal, historiesUIModel, list, list2, historyMarketPriceEntity, (i & 64) != 0 ? null : f, z, z2, z3, onPerformanceLinearChartListener);
        }

        public final TimeFrame getTimeFrameSelected() {
            return this.timeFrameSelected;
        }

        public final BigDecimal getPreviousPrice() {
            return this.previousPrice;
        }

        public final HistoriesUIModel getHistoryUiModel() {
            return this.historyUiModel;
        }

        public final List<TimeFrame> getTimeFrameOptions() {
            return this.timeFrameOptions;
        }

        public final List<String> getLegendPoints() {
            return this.legendPoints;
        }

        public final HistoryMarketPriceEntity getMarketPrice() {
            return this.marketPrice;
        }

        public final Float getLimitChartPrice() {
            return this.limitChartPrice;
        }

        public final boolean getMarketIsOpen() {
            return this.marketIsOpen;
        }

        public final boolean getInfoIconIsVisible() {
            return this.infoIconIsVisible;
        }

        public final boolean getAnimateLine() {
            return this.animateLine;
        }

        public final PerformanceLinearChartView.OnPerformanceLinearChartListener getOnPerformanceLinearChartListener() {
            return this.onPerformanceLinearChartListener;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Alert;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", Device.JsonKeys.MODEL, "Lcom/moneyfarm/ui/models/NotificationUiModel;", "isSticky", "", "<init>", "(Lcom/moneyfarm/ui/models/NotificationUiModel;Z)V", "getModel", "()Lcom/moneyfarm/ui/models/NotificationUiModel;", "()Z", "component1", "component2", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Alert implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final boolean isSticky;
        private final NotificationUiModel model;

        public static /* synthetic */ Alert copy$default(Alert alert, NotificationUiModel notificationUiModel, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                notificationUiModel = alert.model;
            }
            if ((i & 2) != 0) {
                z = alert.isSticky;
            }
            return alert.copy(notificationUiModel, z);
        }

        /* renamed from: component1, reason: from getter */
        public final NotificationUiModel getModel() {
            return this.model;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getIsSticky() {
            return this.isSticky;
        }

        public final Alert copy(NotificationUiModel model, boolean isSticky) {
            Intrinsics.checkNotNullParameter(model, "model");
            return new Alert(model, isSticky);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Alert)) {
                return false;
            }
            Alert alert = (Alert) other;
            return Intrinsics.areEqual(this.model, alert.model) && this.isSticky == alert.isSticky;
        }

        public int hashCode() {
            return (this.model.hashCode() * 31) + Boolean.hashCode(this.isSticky);
        }

        public String toString() {
            return "Alert(model=" + this.model + ", isSticky=" + this.isSticky + ")";
        }

        public Alert(NotificationUiModel model, boolean z) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.model = model;
            this.isSticky = z;
        }

        public /* synthetic */ Alert(NotificationUiModel notificationUiModel, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(notificationUiModel, (i & 2) != 0 ? false : z);
        }

        public final NotificationUiModel getModel() {
            return this.model;
        }

        public final boolean isSticky() {
            return this.isSticky;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$About;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "about", "", "<init>", "(Ljava/lang/String;)V", "getAbout", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class About implements SectionInstrumentDetail {
        public static final int $stable = 0;
        private final String about;

        public static /* synthetic */ About copy$default(About about, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = about.about;
            }
            return about.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getAbout() {
            return this.about;
        }

        public final About copy(String about) {
            Intrinsics.checkNotNullParameter(about, "about");
            return new About(about);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof About) && Intrinsics.areEqual(this.about, ((About) other).about);
        }

        public int hashCode() {
            return this.about.hashCode();
        }

        public String toString() {
            return "About(about=" + this.about + ")";
        }

        public About(String about) {
            Intrinsics.checkNotNullParameter(about, "about");
            this.about = about;
        }

        public final String getAbout() {
            return this.about;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$YourInvestment;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "segmentedInformationModel", "", "Lcom/moneyfarm/sections/instrument/composable/atoms/SegmentedInformationModel;", "<init>", "(Ljava/util/List;)V", "getSegmentedInformationModel", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class YourInvestment implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final List<SegmentedInformationModel> segmentedInformationModel;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ YourInvestment copy$default(YourInvestment yourInvestment, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = yourInvestment.segmentedInformationModel;
            }
            return yourInvestment.copy(list);
        }

        public final List<SegmentedInformationModel> component1() {
            return this.segmentedInformationModel;
        }

        public final YourInvestment copy(List<SegmentedInformationModel> segmentedInformationModel) {
            Intrinsics.checkNotNullParameter(segmentedInformationModel, "segmentedInformationModel");
            return new YourInvestment(segmentedInformationModel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof YourInvestment) && Intrinsics.areEqual(this.segmentedInformationModel, ((YourInvestment) other).segmentedInformationModel);
        }

        public int hashCode() {
            return this.segmentedInformationModel.hashCode();
        }

        public String toString() {
            return "YourInvestment(segmentedInformationModel=" + this.segmentedInformationModel + ")";
        }

        public YourInvestment(List<SegmentedInformationModel> segmentedInformationModel) {
            Intrinsics.checkNotNullParameter(segmentedInformationModel, "segmentedInformationModel");
            this.segmentedInformationModel = segmentedInformationModel;
        }

        public final List<SegmentedInformationModel> getSegmentedInformationModel() {
            return this.segmentedInformationModel;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Overview;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "list", "", "Lcom/moneyfarm/sections/instrument/composable/atoms/InfoBoxItemModel;", "Lcom/moneyfarm/sections/instrument/InstrumentBox;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Overview implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final List<InfoBoxItemModel> list;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Overview copy$default(Overview overview, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = overview.list;
            }
            return overview.copy(list);
        }

        public final List<InfoBoxItemModel> component1() {
            return this.list;
        }

        public final Overview copy(List<InfoBoxItemModel> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            return new Overview(list);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Overview) && Intrinsics.areEqual(this.list, ((Overview) other).list);
        }

        public int hashCode() {
            return this.list.hashCode();
        }

        public String toString() {
            return "Overview(list=" + this.list + ")";
        }

        public Overview(List<InfoBoxItemModel> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
        }

        public final List<InfoBoxItemModel> getList() {
            return this.list;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Details;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "list", "", "Lcom/moneyfarm/sections/instrument/composable/atoms/InfoBoxItemModel;", "Lcom/moneyfarm/sections/instrument/InstrumentBox;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Details implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final List<InfoBoxItemModel> list;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Details copy$default(Details details, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = details.list;
            }
            return details.copy(list);
        }

        public final List<InfoBoxItemModel> component1() {
            return this.list;
        }

        public final Details copy(List<InfoBoxItemModel> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            return new Details(list);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Details) && Intrinsics.areEqual(this.list, ((Details) other).list);
        }

        public int hashCode() {
            return this.list.hashCode();
        }

        public String toString() {
            return "Details(list=" + this.list + ")";
        }

        public Details(List<InfoBoxItemModel> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
        }

        public final List<InfoBoxItemModel> getList() {
            return this.list;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CorporateActionsCalendar;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "portfolioId", "", "stockDetailUIModel", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "items", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Ljava/util/List;)V", "getPortfolioId", "()Ljava/lang/String;", "getStockDetailUIModel", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CorporateActionsCalendar implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final List<CorporateActionEntity> items;
        private final String portfolioId;
        private final StockDetailUIModel stockDetailUIModel;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CorporateActionsCalendar copy$default(CorporateActionsCalendar corporateActionsCalendar, String str, StockDetailUIModel stockDetailUIModel, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = corporateActionsCalendar.portfolioId;
            }
            if ((i & 2) != 0) {
                stockDetailUIModel = corporateActionsCalendar.stockDetailUIModel;
            }
            if ((i & 4) != 0) {
                list = corporateActionsCalendar.items;
            }
            return corporateActionsCalendar.copy(str, stockDetailUIModel, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component2, reason: from getter */
        public final StockDetailUIModel getStockDetailUIModel() {
            return this.stockDetailUIModel;
        }

        public final List<CorporateActionEntity> component3() {
            return this.items;
        }

        public final CorporateActionsCalendar copy(String portfolioId, StockDetailUIModel stockDetailUIModel, List<CorporateActionEntity> items) {
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            Intrinsics.checkNotNullParameter(items, "items");
            return new CorporateActionsCalendar(portfolioId, stockDetailUIModel, items);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CorporateActionsCalendar)) {
                return false;
            }
            CorporateActionsCalendar corporateActionsCalendar = (CorporateActionsCalendar) other;
            return Intrinsics.areEqual(this.portfolioId, corporateActionsCalendar.portfolioId) && Intrinsics.areEqual(this.stockDetailUIModel, corporateActionsCalendar.stockDetailUIModel) && Intrinsics.areEqual(this.items, corporateActionsCalendar.items);
        }

        public int hashCode() {
            String str = this.portfolioId;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.stockDetailUIModel.hashCode()) * 31) + this.items.hashCode();
        }

        public String toString() {
            return "CorporateActionsCalendar(portfolioId=" + this.portfolioId + ", stockDetailUIModel=" + this.stockDetailUIModel + ", items=" + this.items + ")";
        }

        public CorporateActionsCalendar(String str, StockDetailUIModel stockDetailUIModel, List<CorporateActionEntity> items) {
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            Intrinsics.checkNotNullParameter(items, "items");
            this.portfolioId = str;
            this.stockDetailUIModel = stockDetailUIModel;
            this.items = items;
        }

        public final List<CorporateActionEntity> getItems() {
            return this.items;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final StockDetailUIModel getStockDetailUIModel() {
            return this.stockDetailUIModel;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$DataSource;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "title", "", SentryLogEvent.JsonKeys.BODY, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getBody", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class DataSource implements SectionInstrumentDetail {
        public static final int $stable = 0;
        private final String body;
        private final String title;

        public static /* synthetic */ DataSource copy$default(DataSource dataSource, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dataSource.title;
            }
            if ((i & 2) != 0) {
                str2 = dataSource.body;
            }
            return dataSource.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        public final DataSource copy(String title, String body) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            return new DataSource(title, body);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataSource)) {
                return false;
            }
            DataSource dataSource = (DataSource) other;
            return Intrinsics.areEqual(this.title, dataSource.title) && Intrinsics.areEqual(this.body, dataSource.body);
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.body.hashCode();
        }

        public String toString() {
            return "DataSource(title=" + this.title + ", body=" + this.body + ")";
        }

        public DataSource(String title, String body) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            this.title = title;
            this.body = body;
        }

        public final String getBody() {
            return this.body;
        }

        public final String getTitle() {
            return this.title;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateFeatures;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "list", "", "Lcom/moneyfarm/sections/instrument/composable/atoms/InfoBoxItemModel;", "Lcom/moneyfarm/sections/instrument/InstrumentBox;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CertificateFeatures implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final List<InfoBoxItemModel> list;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CertificateFeatures copy$default(CertificateFeatures certificateFeatures, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = certificateFeatures.list;
            }
            return certificateFeatures.copy(list);
        }

        public final List<InfoBoxItemModel> component1() {
            return this.list;
        }

        public final CertificateFeatures copy(List<InfoBoxItemModel> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            return new CertificateFeatures(list);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CertificateFeatures) && Intrinsics.areEqual(this.list, ((CertificateFeatures) other).list);
        }

        public int hashCode() {
            return this.list.hashCode();
        }

        public String toString() {
            return "CertificateFeatures(list=" + this.list + ")";
        }

        public CertificateFeatures(List<InfoBoxItemModel> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
        }

        public final List<InfoBoxItemModel> getList() {
            return this.list;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateInfo;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "list", "", "Lcom/moneyfarm/sections/instrument/composable/atoms/InfoBoxItemModel;", "Lcom/moneyfarm/sections/instrument/InstrumentBox;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CertificateInfo implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final List<InfoBoxItemModel> list;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CertificateInfo copy$default(CertificateInfo certificateInfo, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = certificateInfo.list;
            }
            return certificateInfo.copy(list);
        }

        public final List<InfoBoxItemModel> component1() {
            return this.list;
        }

        public final CertificateInfo copy(List<InfoBoxItemModel> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            return new CertificateInfo(list);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CertificateInfo) && Intrinsics.areEqual(this.list, ((CertificateInfo) other).list);
        }

        public int hashCode() {
            return this.list.hashCode();
        }

        public String toString() {
            return "CertificateInfo(list=" + this.list + ")";
        }

        public CertificateInfo(List<InfoBoxItemModel> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
        }

        public final List<InfoBoxItemModel> getList() {
            return this.list;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateStats;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "list", "", "Lcom/moneyfarm/sections/instrument/composable/atoms/InfoBoxItemModel;", "Lcom/moneyfarm/sections/instrument/InstrumentBox;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CertificateStats implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final List<InfoBoxItemModel> list;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CertificateStats copy$default(CertificateStats certificateStats, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = certificateStats.list;
            }
            return certificateStats.copy(list);
        }

        public final List<InfoBoxItemModel> component1() {
            return this.list;
        }

        public final CertificateStats copy(List<InfoBoxItemModel> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            return new CertificateStats(list);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CertificateStats) && Intrinsics.areEqual(this.list, ((CertificateStats) other).list);
        }

        public int hashCode() {
            return this.list.hashCode();
        }

        public String toString() {
            return "CertificateStats(list=" + this.list + ")";
        }

        public CertificateStats(List<InfoBoxItemModel> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
        }

        public final List<InfoBoxItemModel> getList() {
            return this.list;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\b\u0012\u00060\u0004j\u0002`\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateCosts;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "list", "", "Lcom/moneyfarm/sections/instrument/composable/atoms/InfoBoxItemModel;", "Lcom/moneyfarm/sections/instrument/InstrumentBox;", "<init>", "(Ljava/util/List;)V", "getList", "()Ljava/util/List;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CertificateCosts implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final List<InfoBoxItemModel> list;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CertificateCosts copy$default(CertificateCosts certificateCosts, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = certificateCosts.list;
            }
            return certificateCosts.copy(list);
        }

        public final List<InfoBoxItemModel> component1() {
            return this.list;
        }

        public final CertificateCosts copy(List<InfoBoxItemModel> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            return new CertificateCosts(list);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CertificateCosts) && Intrinsics.areEqual(this.list, ((CertificateCosts) other).list);
        }

        public int hashCode() {
            return this.list.hashCode();
        }

        public String toString() {
            return "CertificateCosts(list=" + this.list + ")";
        }

        public CertificateCosts(List<InfoBoxItemModel> list) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
        }

        public final List<InfoBoxItemModel> getList() {
            return this.list;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Kiid;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "label", "", "documentUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getDocumentUrl", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Kiid implements SectionInstrumentDetail {
        public static final int $stable = 0;
        private final String documentUrl;
        private final String label;

        public static /* synthetic */ Kiid copy$default(Kiid kiid, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = kiid.label;
            }
            if ((i & 2) != 0) {
                str2 = kiid.documentUrl;
            }
            return kiid.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2, reason: from getter */
        public final String getDocumentUrl() {
            return this.documentUrl;
        }

        public final Kiid copy(String label, String documentUrl) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(documentUrl, "documentUrl");
            return new Kiid(label, documentUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Kiid)) {
                return false;
            }
            Kiid kiid = (Kiid) other;
            return Intrinsics.areEqual(this.label, kiid.label) && Intrinsics.areEqual(this.documentUrl, kiid.documentUrl);
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.documentUrl.hashCode();
        }

        public String toString() {
            return "Kiid(label=" + this.label + ", documentUrl=" + this.documentUrl + ")";
        }

        public Kiid(String label, String documentUrl) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(documentUrl, "documentUrl");
            this.label = label;
            this.documentUrl = documentUrl;
        }

        public final String getDocumentUrl() {
            return this.documentUrl;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$CertificateProductBrochure;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "documentUrl", "", "<init>", "(Ljava/lang/String;)V", "getDocumentUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CertificateProductBrochure implements SectionInstrumentDetail {
        public static final int $stable = 0;
        private final String documentUrl;

        public static /* synthetic */ CertificateProductBrochure copy$default(CertificateProductBrochure certificateProductBrochure, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = certificateProductBrochure.documentUrl;
            }
            return certificateProductBrochure.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getDocumentUrl() {
            return this.documentUrl;
        }

        public final CertificateProductBrochure copy(String documentUrl) {
            Intrinsics.checkNotNullParameter(documentUrl, "documentUrl");
            return new CertificateProductBrochure(documentUrl);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CertificateProductBrochure) && Intrinsics.areEqual(this.documentUrl, ((CertificateProductBrochure) other).documentUrl);
        }

        public int hashCode() {
            return this.documentUrl.hashCode();
        }

        public String toString() {
            return "CertificateProductBrochure(documentUrl=" + this.documentUrl + ")";
        }

        public CertificateProductBrochure(String documentUrl) {
            Intrinsics.checkNotNullParameter(documentUrl, "documentUrl");
            this.documentUrl = documentUrl;
        }

        public final String getDocumentUrl() {
            return this.documentUrl;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Fees;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "label", "", "bottomSheetData", "Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;)V", "getLabel", "()Ljava/lang/String;", "getBottomSheetData", "()Lcom/moneyfarm/dialogs/bottomsheets/FeesTableBottomSheet$BottomSheetData;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Fees implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final FeesTableBottomSheet.BottomSheetData bottomSheetData;
        private final String label;

        public static /* synthetic */ Fees copy$default(Fees fees, String str, FeesTableBottomSheet.BottomSheetData bottomSheetData, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fees.label;
            }
            if ((i & 2) != 0) {
                bottomSheetData = fees.bottomSheetData;
            }
            return fees.copy(str, bottomSheetData);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component2, reason: from getter */
        public final FeesTableBottomSheet.BottomSheetData getBottomSheetData() {
            return this.bottomSheetData;
        }

        public final Fees copy(String label, FeesTableBottomSheet.BottomSheetData bottomSheetData) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(bottomSheetData, "bottomSheetData");
            return new Fees(label, bottomSheetData);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Fees)) {
                return false;
            }
            Fees fees = (Fees) other;
            return Intrinsics.areEqual(this.label, fees.label) && Intrinsics.areEqual(this.bottomSheetData, fees.bottomSheetData);
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.bottomSheetData.hashCode();
        }

        public String toString() {
            return "Fees(label=" + this.label + ", bottomSheetData=" + this.bottomSheetData + ")";
        }

        public Fees(String label, FeesTableBottomSheet.BottomSheetData bottomSheetData) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(bottomSheetData, "bottomSheetData");
            this.label = label;
            this.bottomSheetData = bottomSheetData;
        }

        public final FeesTableBottomSheet.BottomSheetData getBottomSheetData() {
            return this.bottomSheetData;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$SSRI;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "progress", "", "<init>", "(I)V", "getProgress", "()I", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class SSRI implements SectionInstrumentDetail {
        public static final int $stable = 0;
        private final int progress;

        public static /* synthetic */ SSRI copy$default(SSRI ssri, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = ssri.progress;
            }
            return ssri.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getProgress() {
            return this.progress;
        }

        public final SSRI copy(int progress) {
            return new SSRI(progress);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SSRI) && this.progress == ((SSRI) other).progress;
        }

        public int hashCode() {
            return Integer.hashCode(this.progress);
        }

        public String toString() {
            return "SSRI(progress=" + this.progress + ")";
        }

        public SSRI(int i) {
            this.progress = i;
        }

        public final int getProgress() {
            return this.progress;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$InstrumentContent;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "currentSelection", "Lcom/moneyfarm/sections/instrument/model/InstrumentInsightType;", "availableSelections", "", "instrumentInsights", "Lcom/moneyfarm/sections/instrument/model/InstrumentInsight;", "<init>", "(Lcom/moneyfarm/sections/instrument/model/InstrumentInsightType;Ljava/util/List;Ljava/util/List;)V", "getCurrentSelection", "()Lcom/moneyfarm/sections/instrument/model/InstrumentInsightType;", "getAvailableSelections", "()Ljava/util/List;", "getInstrumentInsights", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class InstrumentContent implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final List<InstrumentInsightType> availableSelections;
        private final InstrumentInsightType currentSelection;
        private final List<InstrumentInsight> instrumentInsights;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InstrumentContent copy$default(InstrumentContent instrumentContent, InstrumentInsightType instrumentInsightType, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                instrumentInsightType = instrumentContent.currentSelection;
            }
            if ((i & 2) != 0) {
                list = instrumentContent.availableSelections;
            }
            if ((i & 4) != 0) {
                list2 = instrumentContent.instrumentInsights;
            }
            return instrumentContent.copy(instrumentInsightType, list, list2);
        }

        /* renamed from: component1, reason: from getter */
        public final InstrumentInsightType getCurrentSelection() {
            return this.currentSelection;
        }

        public final List<InstrumentInsightType> component2() {
            return this.availableSelections;
        }

        public final List<InstrumentInsight> component3() {
            return this.instrumentInsights;
        }

        public final InstrumentContent copy(InstrumentInsightType currentSelection, List<? extends InstrumentInsightType> availableSelections, List<? extends InstrumentInsight> instrumentInsights) {
            Intrinsics.checkNotNullParameter(currentSelection, "currentSelection");
            Intrinsics.checkNotNullParameter(availableSelections, "availableSelections");
            Intrinsics.checkNotNullParameter(instrumentInsights, "instrumentInsights");
            return new InstrumentContent(currentSelection, availableSelections, instrumentInsights);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InstrumentContent)) {
                return false;
            }
            InstrumentContent instrumentContent = (InstrumentContent) other;
            return this.currentSelection == instrumentContent.currentSelection && Intrinsics.areEqual(this.availableSelections, instrumentContent.availableSelections) && Intrinsics.areEqual(this.instrumentInsights, instrumentContent.instrumentInsights);
        }

        public int hashCode() {
            return (((this.currentSelection.hashCode() * 31) + this.availableSelections.hashCode()) * 31) + this.instrumentInsights.hashCode();
        }

        public String toString() {
            return "InstrumentContent(currentSelection=" + this.currentSelection + ", availableSelections=" + this.availableSelections + ", instrumentInsights=" + this.instrumentInsights + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public InstrumentContent(InstrumentInsightType currentSelection, List<? extends InstrumentInsightType> availableSelections, List<? extends InstrumentInsight> instrumentInsights) {
            Intrinsics.checkNotNullParameter(currentSelection, "currentSelection");
            Intrinsics.checkNotNullParameter(availableSelections, "availableSelections");
            Intrinsics.checkNotNullParameter(instrumentInsights, "instrumentInsights");
            this.currentSelection = currentSelection;
            this.availableSelections = availableSelections;
            this.instrumentInsights = instrumentInsights;
        }

        public /* synthetic */ InstrumentContent(InstrumentInsightType instrumentInsightType, EnumEntries<InstrumentInsightType> enumEntries, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? InstrumentInsightType.Sectors : instrumentInsightType, (i & 2) != 0 ? InstrumentInsightType.getEntries() : enumEntries, list);
        }

        public final InstrumentInsightType getCurrentSelection() {
            return this.currentSelection;
        }

        public final List<InstrumentInsightType> getAvailableSelections() {
            return this.availableSelections;
        }

        public final List<InstrumentInsight> getInstrumentInsights() {
            return this.instrumentInsights;
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0088\u0001\u0002¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$ActiveRecurringPlan;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", "order", "Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "constructor-impl", "(Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;)Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "getOrder", "()Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;", "totalCost", "", "getTotalCost-impl", "(Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;)D", "nextExecutionDate", "Ljava/util/Date;", "getNextExecutionDate-impl", "(Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;)Ljava/util/Date;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;)I", "toString", "", "toString-impl", "(Lcom/moneyfarm/domain/entities/trading/TradingRecurringOrderEntity;)Ljava/lang/String;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes10.dex */
    public static final class ActiveRecurringPlan implements SectionInstrumentDetail {
        private final TradingRecurringOrderEntity order;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ ActiveRecurringPlan m18936boximpl(TradingRecurringOrderEntity tradingRecurringOrderEntity) {
            return new ActiveRecurringPlan(tradingRecurringOrderEntity);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static TradingRecurringOrderEntity m18937constructorimpl(TradingRecurringOrderEntity order) {
            Intrinsics.checkNotNullParameter(order, "order");
            return order;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m18938equalsimpl(TradingRecurringOrderEntity tradingRecurringOrderEntity, Object obj) {
            return (obj instanceof ActiveRecurringPlan) && Intrinsics.areEqual(tradingRecurringOrderEntity, ((ActiveRecurringPlan) obj).m18944unboximpl());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m18939equalsimpl0(TradingRecurringOrderEntity tradingRecurringOrderEntity, TradingRecurringOrderEntity tradingRecurringOrderEntity2) {
            return Intrinsics.areEqual(tradingRecurringOrderEntity, tradingRecurringOrderEntity2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m18942hashCodeimpl(TradingRecurringOrderEntity tradingRecurringOrderEntity) {
            return tradingRecurringOrderEntity.hashCode();
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m18943toStringimpl(TradingRecurringOrderEntity tradingRecurringOrderEntity) {
            return "ActiveRecurringPlan(order=" + tradingRecurringOrderEntity + ")";
        }

        public boolean equals(Object obj) {
            return m18938equalsimpl(this.order, obj);
        }

        public int hashCode() {
            return m18942hashCodeimpl(this.order);
        }

        public String toString() {
            return m18943toStringimpl(this.order);
        }

        /* renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ TradingRecurringOrderEntity m18944unboximpl() {
            return this.order;
        }

        private /* synthetic */ ActiveRecurringPlan(TradingRecurringOrderEntity tradingRecurringOrderEntity) {
            this.order = tradingRecurringOrderEntity;
        }

        public final TradingRecurringOrderEntity getOrder() {
            return this.order;
        }

        /* renamed from: getTotalCost-impl, reason: not valid java name */
        public static final double m18941getTotalCostimpl(TradingRecurringOrderEntity tradingRecurringOrderEntity) {
            return tradingRecurringOrderEntity.getTotalCost();
        }

        /* renamed from: getNextExecutionDate-impl, reason: not valid java name */
        public static final Date m18940getNextExecutionDateimpl(TradingRecurringOrderEntity tradingRecurringOrderEntity) {
            return tradingRecurringOrderEntity.getNextExecutionDate();
        }
    }

    /* compiled from: SectionInstrumentDetail.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$PotentialRecurringPlan;", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail;", InstrumentTradingActivity.PARAM_PORTFOLIO_PRODUCT_ID, "", "portfolioId", "portfolioName", "instrumentId", "stockDetailUIModel", "Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "header", "Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Header;", "projectionValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Header;Ljava/lang/String;)V", "getPortfolioProductId", "()Ljava/lang/String;", "getPortfolioId", "getPortfolioName", "getInstrumentId", "getStockDetailUIModel", "()Lcom/moneyfarm/sections/instrument/model/StockDetailUIModel;", "getHeader", "()Lcom/moneyfarm/sections/instrument/SectionInstrumentDetail$Header;", "getProjectionValue", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class PotentialRecurringPlan implements SectionInstrumentDetail {
        public static final int $stable = 8;
        private final Header header;
        private final String instrumentId;
        private final String portfolioId;
        private final String portfolioName;
        private final String portfolioProductId;
        private final String projectionValue;
        private final StockDetailUIModel stockDetailUIModel;

        public static /* synthetic */ PotentialRecurringPlan copy$default(PotentialRecurringPlan potentialRecurringPlan, String str, String str2, String str3, String str4, StockDetailUIModel stockDetailUIModel, Header header, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = potentialRecurringPlan.portfolioProductId;
            }
            if ((i & 2) != 0) {
                str2 = potentialRecurringPlan.portfolioId;
            }
            if ((i & 4) != 0) {
                str3 = potentialRecurringPlan.portfolioName;
            }
            if ((i & 8) != 0) {
                str4 = potentialRecurringPlan.instrumentId;
            }
            if ((i & 16) != 0) {
                stockDetailUIModel = potentialRecurringPlan.stockDetailUIModel;
            }
            if ((i & 32) != 0) {
                header = potentialRecurringPlan.header;
            }
            if ((i & 64) != 0) {
                str5 = potentialRecurringPlan.projectionValue;
            }
            Header header2 = header;
            String str6 = str5;
            StockDetailUIModel stockDetailUIModel2 = stockDetailUIModel;
            String str7 = str3;
            return potentialRecurringPlan.copy(str, str2, str7, str4, stockDetailUIModel2, header2, str6);
        }

        /* renamed from: component1, reason: from getter */
        public final String getPortfolioProductId() {
            return this.portfolioProductId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getPortfolioId() {
            return this.portfolioId;
        }

        /* renamed from: component3, reason: from getter */
        public final String getPortfolioName() {
            return this.portfolioName;
        }

        /* renamed from: component4, reason: from getter */
        public final String getInstrumentId() {
            return this.instrumentId;
        }

        /* renamed from: component5, reason: from getter */
        public final StockDetailUIModel getStockDetailUIModel() {
            return this.stockDetailUIModel;
        }

        /* renamed from: component6, reason: from getter */
        public final Header getHeader() {
            return this.header;
        }

        /* renamed from: component7, reason: from getter */
        public final String getProjectionValue() {
            return this.projectionValue;
        }

        public final PotentialRecurringPlan copy(String portfolioProductId, String portfolioId, String portfolioName, String instrumentId, StockDetailUIModel stockDetailUIModel, Header header, String projectionValue) {
            Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            Intrinsics.checkNotNullParameter(header, "header");
            return new PotentialRecurringPlan(portfolioProductId, portfolioId, portfolioName, instrumentId, stockDetailUIModel, header, projectionValue);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PotentialRecurringPlan)) {
                return false;
            }
            PotentialRecurringPlan potentialRecurringPlan = (PotentialRecurringPlan) other;
            return Intrinsics.areEqual(this.portfolioProductId, potentialRecurringPlan.portfolioProductId) && Intrinsics.areEqual(this.portfolioId, potentialRecurringPlan.portfolioId) && Intrinsics.areEqual(this.portfolioName, potentialRecurringPlan.portfolioName) && Intrinsics.areEqual(this.instrumentId, potentialRecurringPlan.instrumentId) && Intrinsics.areEqual(this.stockDetailUIModel, potentialRecurringPlan.stockDetailUIModel) && Intrinsics.areEqual(this.header, potentialRecurringPlan.header) && Intrinsics.areEqual(this.projectionValue, potentialRecurringPlan.projectionValue);
        }

        public int hashCode() {
            int hashCode = ((((((((((this.portfolioProductId.hashCode() * 31) + this.portfolioId.hashCode()) * 31) + this.portfolioName.hashCode()) * 31) + this.instrumentId.hashCode()) * 31) + this.stockDetailUIModel.hashCode()) * 31) + this.header.hashCode()) * 31;
            String str = this.projectionValue;
            return hashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "PotentialRecurringPlan(portfolioProductId=" + this.portfolioProductId + ", portfolioId=" + this.portfolioId + ", portfolioName=" + this.portfolioName + ", instrumentId=" + this.instrumentId + ", stockDetailUIModel=" + this.stockDetailUIModel + ", header=" + this.header + ", projectionValue=" + this.projectionValue + ")";
        }

        public PotentialRecurringPlan(String portfolioProductId, String portfolioId, String portfolioName, String instrumentId, StockDetailUIModel stockDetailUIModel, Header header, String str) {
            Intrinsics.checkNotNullParameter(portfolioProductId, "portfolioProductId");
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            Intrinsics.checkNotNullParameter(portfolioName, "portfolioName");
            Intrinsics.checkNotNullParameter(instrumentId, "instrumentId");
            Intrinsics.checkNotNullParameter(stockDetailUIModel, "stockDetailUIModel");
            Intrinsics.checkNotNullParameter(header, "header");
            this.portfolioProductId = portfolioProductId;
            this.portfolioId = portfolioId;
            this.portfolioName = portfolioName;
            this.instrumentId = instrumentId;
            this.stockDetailUIModel = stockDetailUIModel;
            this.header = header;
            this.projectionValue = str;
        }

        public final String getPortfolioProductId() {
            return this.portfolioProductId;
        }

        public final String getPortfolioId() {
            return this.portfolioId;
        }

        public final String getPortfolioName() {
            return this.portfolioName;
        }

        public final String getInstrumentId() {
            return this.instrumentId;
        }

        public final StockDetailUIModel getStockDetailUIModel() {
            return this.stockDetailUIModel;
        }

        public final Header getHeader() {
            return this.header;
        }

        public final String getProjectionValue() {
            return this.projectionValue;
        }
    }
}
