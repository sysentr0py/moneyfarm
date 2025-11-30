package com.moneyfarm.ntp;

import android.os.SystemClock;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NTPResponse.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B!\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\t\u0010\u001a\u001a\u00020\u0003HÂ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÂ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÂ\u0003J,\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÀ\u0001¢\u0006\u0002\b\u001eJ\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u000e\u0010\u0012\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006\""}, d2 = {"Lcom/moneyfarm/ntp/NTPResponse;", "", "packet", "", "clientRequestSystemTime", "", "clientRequestElapsedTime", "<init>", "([BJJ)V", "clientResponseElapsedTime", "responseTime", "originateTime", "getOriginateTime", "()J", "receiveTime", "getReceiveTime", "transmitTime", "getTransmitTime", "clockOffset", "ntpTime", "getNtpTime", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "component1", "component2", "component3", "copy", "copy$ntp_client_playStoreRelease", "toString", "", "Companion", "ntp-client_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class NTPResponse {
    private static final Companion Companion = new Companion(null);
    private static final long OFFSET_1900_TO_1970 = 2208988800L;
    private static final int ORIGINATE_TIME_OFFSET = 24;
    private static final int RECEIVE_TIME_OFFSET = 32;
    private static final int REFERENCE_TIME_OFFSET = 16;
    private static final int TRANSMIT_TIME_OFFSET = 40;
    private final long clientRequestElapsedTime;
    private final long clientRequestSystemTime;
    private final long clientResponseElapsedTime;
    private final long clockOffset;
    private final long ntpTime;
    private final long originateTime;
    private final byte[] packet;
    private final long receiveTime;
    private final long responseTime;
    private final long transmitTime;

    /* renamed from: component1, reason: from getter */
    private final byte[] getPacket() {
        return this.packet;
    }

    /* renamed from: component2, reason: from getter */
    private final long getClientRequestSystemTime() {
        return this.clientRequestSystemTime;
    }

    /* renamed from: component3, reason: from getter */
    private final long getClientRequestElapsedTime() {
        return this.clientRequestElapsedTime;
    }

    public static /* synthetic */ NTPResponse copy$ntp_client_playStoreRelease$default(NTPResponse nTPResponse, byte[] bArr, long j, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            bArr = nTPResponse.packet;
        }
        if ((i & 2) != 0) {
            j = nTPResponse.clientRequestSystemTime;
        }
        if ((i & 4) != 0) {
            j2 = nTPResponse.clientRequestElapsedTime;
        }
        return nTPResponse.copy$ntp_client_playStoreRelease(bArr, j, j2);
    }

    public final NTPResponse copy$ntp_client_playStoreRelease(byte[] packet, long clientRequestSystemTime, long clientRequestElapsedTime) {
        Intrinsics.checkNotNullParameter(packet, "packet");
        return new NTPResponse(packet, clientRequestSystemTime, clientRequestElapsedTime);
    }

    public String toString() {
        return "NTPResponse(packet=" + Arrays.toString(this.packet) + ", clientRequestSystemTime=" + this.clientRequestSystemTime + ", clientRequestElapsedTime=" + this.clientRequestElapsedTime + ")";
    }

    public NTPResponse(byte[] packet, long j, long j2) {
        Intrinsics.checkNotNullParameter(packet, "packet");
        this.packet = packet;
        this.clientRequestSystemTime = j;
        this.clientRequestElapsedTime = j2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.clientResponseElapsedTime = elapsedRealtime;
        long j3 = j + (elapsedRealtime - j2);
        this.responseTime = j3;
        Companion companion = Companion;
        long readTimeStamp = companion.readTimeStamp(packet, 24);
        this.originateTime = readTimeStamp;
        long readTimeStamp2 = companion.readTimeStamp(packet, 32);
        this.receiveTime = readTimeStamp2;
        long readTimeStamp3 = companion.readTimeStamp(packet, 40);
        this.transmitTime = readTimeStamp3;
        long j4 = ((readTimeStamp2 - readTimeStamp) + (readTimeStamp3 - j3)) / 2;
        this.clockOffset = j4;
        this.ntpTime = j3 + j4;
    }

    public final long getOriginateTime() {
        return this.originateTime;
    }

    public final long getReceiveTime() {
        return this.receiveTime;
    }

    public final long getTransmitTime() {
        return this.transmitTime;
    }

    public final long getNtpTime() {
        return this.ntpTime;
    }

    /* compiled from: NTPResponse.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002J\u0018\u0010\u000f\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ntp/NTPResponse$Companion;", "", "<init>", "()V", "REFERENCE_TIME_OFFSET", "", "ORIGINATE_TIME_OFFSET", "RECEIVE_TIME_OFFSET", "TRANSMIT_TIME_OFFSET", "OFFSET_1900_TO_1970", "", "read32", "buffer", "", TypedValues.CycleType.S_WAVE_OFFSET, "readTimeStamp", "ntp-client_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final long read32(byte[] buffer, int offset) {
            int i = buffer[offset];
            int i2 = buffer[offset + 1];
            int i3 = buffer[offset + 2];
            int i4 = buffer[offset + 3];
            if ((i & 128) == 128) {
                i = (i & 127) + 128;
            }
            if ((i2 & 128) == 128) {
                i2 = (i2 & 127) + 128;
            }
            if ((i3 & 128) == 128) {
                i3 = (i3 & 127) + 128;
            }
            if ((i4 & 128) == 128) {
                i4 = (i4 & 127) + 128;
            }
            return (i << 24) + (i2 << 16) + (i3 << 8) + i4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final long readTimeStamp(byte[] buffer, int offset) {
            return ((read32(buffer, offset) - NTPResponse.OFFSET_1900_TO_1970) * 1000) + ((read32(buffer, offset + 4) * 1000) / 4294967296L);
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.moneyfarm.ntp.NTPResponse");
        NTPResponse nTPResponse = (NTPResponse) other;
        return Arrays.equals(this.packet, nTPResponse.packet) && this.clientRequestSystemTime == nTPResponse.clientRequestSystemTime && this.clientRequestElapsedTime == nTPResponse.clientRequestElapsedTime;
    }

    public int hashCode() {
        return (((Arrays.hashCode(this.packet) * 31) + Long.hashCode(this.clientRequestSystemTime)) * 31) + Long.hashCode(this.clientRequestElapsedTime);
    }
}
