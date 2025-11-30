package com.moneyfarm.sections.account.invite;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.promotions.ReferralCodesResponseEntity;
import com.moneyfarm.domain.repository.PromotionsRepository;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: InviteViewModel.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001<B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u00104\u001a\u000205J\u000e\u00106\u001a\u0002052\u0006\u00107\u001a\u000208J\u000e\u00109\u001a\u0002052\u0006\u0010:\u001a\u00020;R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u000e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0010\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000bR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u000bR\u0011\u0010\u0018\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u001a\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u000bR\u0011\u0010\u001c\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u000bR\u0011\u0010\u001e\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u000bR\u0011\u0010 \u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b!\u0010\u000bR\u0011\u0010\"\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b#\u0010\u000bR\u001a\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0%X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020'0&0)8F¢\u0006\u0006\u001a\u0004\b*\u0010+R&\u0010,\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006="}, d2 = {"Lcom/moneyfarm/sections/account/invite/InviteViewModel;", "Lcom/moneyfarm/MfViewModel;", "promotionsRepository", "Lcom/moneyfarm/domain/repository/PromotionsRepository;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "<init>", "(Lcom/moneyfarm/domain/repository/PromotionsRepository;Lcom/moneyfarm/core/facilities/tracking/Trackers;)V", "inviteTitle", "", "getInviteTitle", "()Ljava/lang/String;", "inviteHeaderTitle", "getInviteHeaderTitle", "inviteHeaderMarkdown", "getInviteHeaderMarkdown", "inviteCtaShare", "getInviteCtaShare", "inviteCtaShareIcon", "Lcom/moneyfarm/ds/IconInterface;", "getInviteCtaShareIcon", "()Lcom/moneyfarm/ds/IconInterface;", "inviteCtaQrCode", "getInviteCtaQrCode", "inviteCtaQrCodeIcon", "getInviteCtaQrCodeIcon", "inviteQrCodeTitle", "getInviteQrCodeTitle", "inviteQrCodeMarkdown", "getInviteQrCodeMarkdown", "inviteQrCodeDismiss", "getInviteQrCodeDismiss", "inviteRulesTitle", "getInviteRulesTitle", "inviteRulesUrl", "getInviteRulesUrl", "mShareLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/account/invite/InviteViewModel$ShareData;", "shareLiveData", "Landroidx/lifecycle/LiveData;", "getShareLiveData", "()Landroidx/lifecycle/LiveData;", "referralCodes", "Lcom/moneyfarm/domain/entities/promotions/ReferralCodesResponseEntity;", "getReferralCodes$annotations", "()V", "getReferralCodes", "()Lcom/moneyfarm/domain/entities/promotions/ReferralCodesResponseEntity;", "setReferralCodes", "(Lcom/moneyfarm/domain/entities/promotions/ReferralCodesResponseEntity;)V", "fetchInviteLink", "", "onInvite", "context", "Landroid/content/Context;", "onGenerateQrCode", RRWebVideoEvent.JsonKeys.SIZE, "", "ShareData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InviteViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableLiveData<LiveDataResult<ShareData>> mShareLiveData;
    private final PromotionsRepository promotionsRepository;
    private ReferralCodesResponseEntity referralCodes;
    private final Trackers trackers;

    public static /* synthetic */ void getReferralCodes$annotations() {
    }

    public final IconInterface getInviteCtaShareIcon() {
        return null;
    }

    public InviteViewModel(PromotionsRepository promotionsRepository, Trackers trackers) {
        Intrinsics.checkNotNullParameter(promotionsRepository, "promotionsRepository");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        this.promotionsRepository = promotionsRepository;
        this.trackers = trackers;
        this.mShareLiveData = new MutableLiveData<>();
    }

    /* compiled from: InviteViewModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/account/invite/InviteViewModel$ShareData;", "", "ShareLinkData", "ShareQrCodeData", "Lcom/moneyfarm/sections/account/invite/InviteViewModel$ShareData$ShareLinkData;", "Lcom/moneyfarm/sections/account/invite/InviteViewModel$ShareData$ShareQrCodeData;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface ShareData {

        /* compiled from: InviteViewModel.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moneyfarm/sections/account/invite/InviteViewModel$ShareData$ShareLinkData;", "Lcom/moneyfarm/sections/account/invite/InviteViewModel$ShareData;", "<init>", "()V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class ShareLinkData implements ShareData {
            public static final int $stable = 0;
            public static final ShareLinkData INSTANCE = new ShareLinkData();

            private ShareLinkData() {
            }
        }

        /* compiled from: InviteViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/account/invite/InviteViewModel$ShareData$ShareQrCodeData;", "Lcom/moneyfarm/sections/account/invite/InviteViewModel$ShareData;", "qrCode", "Landroid/graphics/Bitmap;", "<init>", "(Landroid/graphics/Bitmap;)V", "getQrCode", "()Landroid/graphics/Bitmap;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ShareQrCodeData implements ShareData {
            public static final int $stable = 8;
            private final Bitmap qrCode;

            public static /* synthetic */ ShareQrCodeData copy$default(ShareQrCodeData shareQrCodeData, Bitmap bitmap, int i, Object obj) {
                if ((i & 1) != 0) {
                    bitmap = shareQrCodeData.qrCode;
                }
                return shareQrCodeData.copy(bitmap);
            }

            /* renamed from: component1, reason: from getter */
            public final Bitmap getQrCode() {
                return this.qrCode;
            }

            public final ShareQrCodeData copy(Bitmap qrCode) {
                Intrinsics.checkNotNullParameter(qrCode, "qrCode");
                return new ShareQrCodeData(qrCode);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShareQrCodeData) && Intrinsics.areEqual(this.qrCode, ((ShareQrCodeData) other).qrCode);
            }

            public int hashCode() {
                return this.qrCode.hashCode();
            }

            public String toString() {
                return "ShareQrCodeData(qrCode=" + this.qrCode + ")";
            }

            public ShareQrCodeData(Bitmap qrCode) {
                Intrinsics.checkNotNullParameter(qrCode, "qrCode");
                this.qrCode = qrCode;
            }

            public final Bitmap getQrCode() {
                return this.qrCode;
            }
        }
    }

    public final String getInviteTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14124getInviteMgmTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getInviteHeaderTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14117getInviteMgmHeaderTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getInviteHeaderMarkdown() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14116getInviteMgmHeaderMarkdownJxLJQgU(), new MfSParam[0]);
    }

    public final String getInviteCtaShare() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14115getInviteMgmCtaShareJxLJQgU(), new MfSParam[0]);
    }

    public final String getInviteCtaQrCode() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14114getInviteMgmCtaQrCodeJxLJQgU(), new MfSParam[0]);
    }

    public final IconInterface getInviteCtaQrCodeIcon() {
        return HugeIcons.INSTANCE.getIcon("qr-code");
    }

    public final String getInviteQrCodeTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14119getInviteMgmQrCodeTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getInviteQrCodeMarkdown() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14118getInviteMgmQrCodeMarkdownJxLJQgU(), new MfSParam[0]);
    }

    public final String getInviteQrCodeDismiss() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13902getGenericCtaDismissJxLJQgU(), new MfSParam[0]);
    }

    public final String getInviteRulesTitle() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14120getInviteMgmRulesTitleJxLJQgU(), new MfSParam[0]);
    }

    public final String getInviteRulesUrl() {
        return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14121getInviteMgmRulesUrlJxLJQgU(), new MfSParam[0]);
    }

    public final LiveData<LiveDataResult<ShareData>> getShareLiveData() {
        return this.mShareLiveData;
    }

    public final ReferralCodesResponseEntity getReferralCodes() {
        return this.referralCodes;
    }

    public final void setReferralCodes(ReferralCodesResponseEntity referralCodesResponseEntity) {
        this.referralCodes = referralCodesResponseEntity;
    }

    public final void fetchInviteLink() {
        this.mShareLiveData.setValue(new LiveDataResult.Loading(true, null, 2, null));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new InviteViewModel$fetchInviteLink$1(this, null), 3, null);
    }

    public final void onInvite(Context context) {
        String invitationLink;
        Intrinsics.checkNotNullParameter(context, "context");
        ReferralCodesResponseEntity referralCodesResponseEntity = this.referralCodes;
        if (referralCodesResponseEntity == null || (invitationLink = referralCodesResponseEntity.getInvitationLink()) == null) {
            this.mShareLiveData.setValue(new LiveDataResult.Failure(MfErrorEntity.EmptyError.INSTANCE));
            return;
        }
        this.mShareLiveData.setValue(new LiveDataResult.Success(ShareData.ShareLinkData.INSTANCE));
        this.trackers.trackEvent(new TrackableEvent.Invite());
        CommonUtils.INSTANCE.startActivityShareInvite(context, getInviteCtaShare(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14123getInviteMgmShareSubjectJxLJQgU(), new MfSParam[0]), invitationLink);
    }

    public final void onGenerateQrCode(int size) {
        String invitationLink;
        ReferralCodesResponseEntity referralCodesResponseEntity = this.referralCodes;
        if (referralCodesResponseEntity == null || (invitationLink = referralCodesResponseEntity.getInvitationLink()) == null) {
            this.mShareLiveData.setValue(new LiveDataResult.Failure(MfErrorEntity.EmptyError.INSTANCE));
            return;
        }
        BitMatrix encode = new QRCodeWriter().encode(invitationLink, BarcodeFormat.QR_CODE, size, size, MapsKt.mapOf(TuplesKt.to(EncodeHintType.MARGIN, 0)));
        MutableLiveData<LiveDataResult<ShareData>> mutableLiveData = this.mShareLiveData;
        Bitmap createBitmap = Bitmap.createBitmap(encode.getWidth(), encode.getHeight(), Bitmap.Config.RGB_565);
        int width = encode.getWidth();
        for (int i = 0; i < width; i++) {
            int height = encode.getHeight();
            for (int i2 = 0; i2 < height; i2++) {
                createBitmap.setPixel(i, i2, encode.get(i, i2) ? ViewCompat.MEASURED_STATE_MASK : -1);
            }
        }
        Intrinsics.checkNotNullExpressionValue(createBitmap, "apply(...)");
        mutableLiveData.setValue(new LiveDataResult.Success(new ShareData.ShareQrCodeData(createBitmap)));
    }
}
