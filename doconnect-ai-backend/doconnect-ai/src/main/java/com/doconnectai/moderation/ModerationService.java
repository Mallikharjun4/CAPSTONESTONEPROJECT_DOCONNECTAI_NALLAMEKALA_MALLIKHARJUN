package com.doconnectai.moderation;

public interface ModerationService {

    ModerationResponse checkContent(
            ModerationRequest request);

    ModerationResponse aiCheckContent(
            ModerationRequest request);
}


/*package com.doconnectai.moderation;

public interface ModerationService {

    ModerationResponse checkContent(
            ModerationRequest request);
}*/