package com.moneyfarm.data.mappers.portfolio;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.network.model.PortfolioReportResponse;
import com.moneyfarm.data.network.model.PortfolioReportStatus;
import com.moneyfarm.data.network.model.ReportDetails;
import com.moneyfarm.domain.entities.portfolio.PortfolioReportEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioReportMapper.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolio/PortfolioReportMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/network/model/PortfolioReportResponse;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioReportEntity;", "<init>", "()V", "dateFormat", "Ljava/text/SimpleDateFormat;", "mapFrom", "from", "parseDate", "Ljava/util/Date;", "dateString", "", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PortfolioReportMapper implements Mapper<PortfolioReportResponse, PortfolioReportEntity> {
    private final SimpleDateFormat dateFormat;

    /* compiled from: PortfolioReportMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PortfolioReportStatus.values().length];
            try {
                iArr[PortfolioReportStatus.PROCESSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PortfolioReportStatus.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PortfolioReportStatus.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PortfolioReportMapper() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        this.dateFormat = simpleDateFormat;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioReportEntity mapFrom(PortfolioReportResponse from) {
        PortfolioReportEntity.Status status;
        Intrinsics.checkNotNullParameter(from, "from");
        PortfolioReportStatus fromString = PortfolioReportStatus.INSTANCE.fromString(from.getStatus());
        int i = fromString == null ? -1 : WhenMappings.$EnumSwitchMapping$0[fromString.ordinal()];
        if (i == -1) {
            status = PortfolioReportEntity.Status.ERROR;
        } else if (i == 1) {
            status = PortfolioReportEntity.Status.PROCESSING;
        } else if (i == 2) {
            status = PortfolioReportEntity.Status.READY;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            status = PortfolioReportEntity.Status.ERROR;
        }
        ReportDetails reportDetails = from.getReportDetails();
        return new PortfolioReportEntity(status, reportDetails != null ? new PortfolioReportEntity.Details(reportDetails.getDetailsMarkdown().getValue(), parseDate(reportDetails.getCreatedAt()), reportDetails.getExternalId()) : null);
    }

    private final Date parseDate(String dateString) {
        Date parse = this.dateFormat.parse(dateString);
        return parse == null ? new Date() : parse;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PortfolioReportResponse mapTo(PortfolioReportEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedOperationException("Mapping from entity to response is not supported");
    }
}
