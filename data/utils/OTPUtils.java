package com.moneyfarm.data.utils;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.auth0.android.guardian.sdk.Enrollment;
import com.auth0.android.guardian.sdk.otp.TOTP;
import com.auth0.android.guardian.sdk.otp.utils.Base32;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OTPUtils.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u0004\u0018\u00010\tJ\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/data/utils/OTPUtils;", "", "enrollment", "Lcom/auth0/android/guardian/sdk/Enrollment;", "<init>", "(Lcom/auth0/android/guardian/sdk/Enrollment;)V", "mOTPGenerator", "Lcom/auth0/android/guardian/sdk/otp/TOTP;", "generate", "", TypedValues.CycleType.S_WAVE_PERIOD, "", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class OTPUtils {
    private final TOTP mOTPGenerator;

    public OTPUtils(Enrollment enrollment) {
        TOTP totp;
        if (enrollment == null || enrollment.getDigits() == null || enrollment.getPeriod() == null) {
            totp = null;
        } else {
            String algorithm = enrollment.getAlgorithm();
            byte[] decode = Base32.decode(enrollment.getSecret());
            Integer digits = enrollment.getDigits();
            Intrinsics.checkNotNull(digits);
            int intValue = digits.intValue();
            Integer period = enrollment.getPeriod();
            Intrinsics.checkNotNull(period);
            totp = new TOTP(algorithm, decode, intValue, period.intValue());
        }
        this.mOTPGenerator = totp;
    }

    public final String generate() {
        TOTP totp = this.mOTPGenerator;
        if (totp != null) {
            return totp.generate();
        }
        return null;
    }

    public final String generate(long period) {
        TOTP totp = this.mOTPGenerator;
        if (totp != null) {
            return totp.generate(period);
        }
        return null;
    }
}
