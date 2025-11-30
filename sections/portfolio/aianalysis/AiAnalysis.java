package com.moneyfarm.sections.portfolio.aianalysis;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.Date;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AiAnalysisViewModel.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis;", "", "<init>", "()V", "State", "FailedOperation", "UserIntent", "NavigationEvent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AiAnalysis {
    public static final int $stable = 0;
    public static final AiAnalysis INSTANCE = new AiAnalysis();

    /* compiled from: AiAnalysisViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bv\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$NavigationEvent;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface NavigationEvent {
    }

    /* compiled from: AiAnalysisViewModel.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State;", "", "Empty", "Generating", "Slow", "Ready", "Error", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State$Empty;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State$Error;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State$Generating;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State$Ready;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State$Slow;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface State {

        /* compiled from: AiAnalysisViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State$Empty;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Empty implements State {
            public static final int $stable = 0;
            public static final Empty INSTANCE = new Empty();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Empty)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1876481295;
            }

            public String toString() {
                return "Empty";
            }

            private Empty() {
            }
        }

        /* compiled from: AiAnalysisViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State$Generating;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Generating implements State {
            public static final int $stable = 0;
            public static final Generating INSTANCE = new Generating();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Generating)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -1614290320;
            }

            public String toString() {
                return "Generating";
            }

            private Generating() {
            }
        }

        /* compiled from: AiAnalysisViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State$Slow;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Slow implements State {
            public static final int $stable = 0;
            public static final Slow INSTANCE = new Slow();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Slow)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -770336257;
            }

            public String toString() {
                return "Slow";
            }

            private Slow() {
            }
        }

        /* compiled from: AiAnalysisViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State$Ready;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State;", "content", "", "formattedDate", "readingTimeMinutes", "", "createdAt", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/Date;)V", "getContent", "()Ljava/lang/String;", "getFormattedDate", "getReadingTimeMinutes", "()I", "getCreatedAt", "()Ljava/util/Date;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Ready implements State {
            public static final int $stable = 8;
            private final String content;
            private final Date createdAt;
            private final String formattedDate;
            private final int readingTimeMinutes;

            public static /* synthetic */ Ready copy$default(Ready ready, String str, String str2, int i, Date date, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    str = ready.content;
                }
                if ((i2 & 2) != 0) {
                    str2 = ready.formattedDate;
                }
                if ((i2 & 4) != 0) {
                    i = ready.readingTimeMinutes;
                }
                if ((i2 & 8) != 0) {
                    date = ready.createdAt;
                }
                return ready.copy(str, str2, i, date);
            }

            /* renamed from: component1, reason: from getter */
            public final String getContent() {
                return this.content;
            }

            /* renamed from: component2, reason: from getter */
            public final String getFormattedDate() {
                return this.formattedDate;
            }

            /* renamed from: component3, reason: from getter */
            public final int getReadingTimeMinutes() {
                return this.readingTimeMinutes;
            }

            /* renamed from: component4, reason: from getter */
            public final Date getCreatedAt() {
                return this.createdAt;
            }

            public final Ready copy(String content, String formattedDate, int readingTimeMinutes, Date createdAt) {
                Intrinsics.checkNotNullParameter(content, "content");
                Intrinsics.checkNotNullParameter(formattedDate, "formattedDate");
                Intrinsics.checkNotNullParameter(createdAt, "createdAt");
                return new Ready(content, formattedDate, readingTimeMinutes, createdAt);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Ready)) {
                    return false;
                }
                Ready ready = (Ready) other;
                return Intrinsics.areEqual(this.content, ready.content) && Intrinsics.areEqual(this.formattedDate, ready.formattedDate) && this.readingTimeMinutes == ready.readingTimeMinutes && Intrinsics.areEqual(this.createdAt, ready.createdAt);
            }

            public int hashCode() {
                return (((((this.content.hashCode() * 31) + this.formattedDate.hashCode()) * 31) + Integer.hashCode(this.readingTimeMinutes)) * 31) + this.createdAt.hashCode();
            }

            public String toString() {
                return "Ready(content=" + this.content + ", formattedDate=" + this.formattedDate + ", readingTimeMinutes=" + this.readingTimeMinutes + ", createdAt=" + this.createdAt + ")";
            }

            public Ready(String content, String formattedDate, int i, Date createdAt) {
                Intrinsics.checkNotNullParameter(content, "content");
                Intrinsics.checkNotNullParameter(formattedDate, "formattedDate");
                Intrinsics.checkNotNullParameter(createdAt, "createdAt");
                this.content = content;
                this.formattedDate = formattedDate;
                this.readingTimeMinutes = i;
                this.createdAt = createdAt;
            }

            public final String getContent() {
                return this.content;
            }

            public final Date getCreatedAt() {
                return this.createdAt;
            }

            public final String getFormattedDate() {
                return this.formattedDate;
            }

            public final int getReadingTimeMinutes() {
                return this.readingTimeMinutes;
            }
        }

        /* compiled from: AiAnalysisViewModel.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State$Error;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$State;", "message", "", "portfolioId", "failedOperation", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$FailedOperation;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$FailedOperation;)V", "getMessage", "()Ljava/lang/String;", "getPortfolioId", "getFailedOperation", "()Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$FailedOperation;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Error implements State {
            public static final int $stable = 0;
            private final FailedOperation failedOperation;
            private final String message;
            private final String portfolioId;

            public static /* synthetic */ Error copy$default(Error error, String str, String str2, FailedOperation failedOperation, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = error.message;
                }
                if ((i & 2) != 0) {
                    str2 = error.portfolioId;
                }
                if ((i & 4) != 0) {
                    failedOperation = error.failedOperation;
                }
                return error.copy(str, str2, failedOperation);
            }

            /* renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            /* renamed from: component2, reason: from getter */
            public final String getPortfolioId() {
                return this.portfolioId;
            }

            /* renamed from: component3, reason: from getter */
            public final FailedOperation getFailedOperation() {
                return this.failedOperation;
            }

            public final Error copy(String message, String portfolioId, FailedOperation failedOperation) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                Intrinsics.checkNotNullParameter(failedOperation, "failedOperation");
                return new Error(message, portfolioId, failedOperation);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.areEqual(this.message, error.message) && Intrinsics.areEqual(this.portfolioId, error.portfolioId) && this.failedOperation == error.failedOperation;
            }

            public int hashCode() {
                return (((this.message.hashCode() * 31) + this.portfolioId.hashCode()) * 31) + this.failedOperation.hashCode();
            }

            public String toString() {
                return "Error(message=" + this.message + ", portfolioId=" + this.portfolioId + ", failedOperation=" + this.failedOperation + ")";
            }

            public Error(String message, String portfolioId, FailedOperation failedOperation) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                Intrinsics.checkNotNullParameter(failedOperation, "failedOperation");
                this.message = message;
                this.portfolioId = portfolioId;
                this.failedOperation = failedOperation;
            }

            public final FailedOperation getFailedOperation() {
                return this.failedOperation;
            }

            public final String getMessage() {
                return this.message;
            }

            public final String getPortfolioId() {
                return this.portfolioId;
            }
        }
    }

    private AiAnalysis() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AiAnalysisViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$FailedOperation;", "", "<init>", "(Ljava/lang/String;I)V", "LOAD_REPORT", "CREATE_REPORT", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class FailedOperation {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ FailedOperation[] $VALUES;
        public static final FailedOperation LOAD_REPORT = new FailedOperation("LOAD_REPORT", 0);
        public static final FailedOperation CREATE_REPORT = new FailedOperation("CREATE_REPORT", 1);

        private static final /* synthetic */ FailedOperation[] $values() {
            return new FailedOperation[]{LOAD_REPORT, CREATE_REPORT};
        }

        public static EnumEntries<FailedOperation> getEntries() {
            return $ENTRIES;
        }

        public static FailedOperation valueOf(String str) {
            return (FailedOperation) Enum.valueOf(FailedOperation.class, str);
        }

        public static FailedOperation[] values() {
            return (FailedOperation[]) $VALUES.clone();
        }

        private FailedOperation(String str, int i) {
        }

        static {
            FailedOperation[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: AiAnalysisViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$UserIntent;", "", "LoadReport", "CreateReport", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$UserIntent$CreateReport;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$UserIntent$LoadReport;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface UserIntent {

        /* compiled from: AiAnalysisViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$UserIntent$LoadReport;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$UserIntent;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class LoadReport implements UserIntent {
            public static final int $stable = 0;
            private final String portfolioId;

            public static /* synthetic */ LoadReport copy$default(LoadReport loadReport, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = loadReport.portfolioId;
                }
                return loadReport.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getPortfolioId() {
                return this.portfolioId;
            }

            public final LoadReport copy(String portfolioId) {
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                return new LoadReport(portfolioId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof LoadReport) && Intrinsics.areEqual(this.portfolioId, ((LoadReport) other).portfolioId);
            }

            public int hashCode() {
                return this.portfolioId.hashCode();
            }

            public String toString() {
                return "LoadReport(portfolioId=" + this.portfolioId + ")";
            }

            public LoadReport(String portfolioId) {
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                this.portfolioId = portfolioId;
            }

            public final String getPortfolioId() {
                return this.portfolioId;
            }
        }

        /* compiled from: AiAnalysisViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$UserIntent$CreateReport;", "Lcom/moneyfarm/sections/portfolio/aianalysis/AiAnalysis$UserIntent;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class CreateReport implements UserIntent {
            public static final int $stable = 0;
            private final String portfolioId;

            public static /* synthetic */ CreateReport copy$default(CreateReport createReport, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = createReport.portfolioId;
                }
                return createReport.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getPortfolioId() {
                return this.portfolioId;
            }

            public final CreateReport copy(String portfolioId) {
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                return new CreateReport(portfolioId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CreateReport) && Intrinsics.areEqual(this.portfolioId, ((CreateReport) other).portfolioId);
            }

            public int hashCode() {
                return this.portfolioId.hashCode();
            }

            public String toString() {
                return "CreateReport(portfolioId=" + this.portfolioId + ")";
            }

            public CreateReport(String portfolioId) {
                Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                this.portfolioId = portfolioId;
            }

            public final String getPortfolioId() {
                return this.portfolioId;
            }
        }
    }
}
